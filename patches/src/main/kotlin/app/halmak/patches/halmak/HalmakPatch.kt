package app.halmak.patches.halmak

import app.halmak.patches.defcache.keyboardDefCacheRefreshPatch
import app.halmak.patches.shared.Constants.COMPATIBILITY_GBOARD
import app.halmak.patches.shared.ResourceIds
import app.halmak.patches.shared.writeBundled
import app.halmak.patches.signature.signatureCheckBypassPatch
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.patch.stringOption

/*
 * Halmak layout (user's FUTO screenshot transcription, 2026-12-11) on the
 * English letter board of Gboard 18.6.3.1002251336-release-arm64-v8a
 * (reference ids below are this build's ids; see /halmak/ids/):
 *
 *     w l r b z q u d j
 *     s h n t * a e o i
 *     f m v c g p x k y
 *
 * 26 letters, each exactly once, plus a literal '*' key at home-row centre.
 *
 * Mechanism (following the twelvehouse/gboard-ios-style-jp-en-morphe-patches
 * resource-patch precedent, GPL-3.0): bundled XML resources are written into
 * the APK and selected for English only, appended last so they win (Gboard
 * resolves keyboard definitions by include order; last include wins):
 *
 * 1. Body selection (xml 0x7f17073e, the phone body selector of the COLEMAK
 *    prime merge def 0x7f17073d): an `else_if` for English selects the new
 *    `halmak_body` layout on phones in normal mode, inserted right before
 *    the stock `<else>` that selects the stock Colemak body (0x7f0e02c5).
 *    Halmak therefore lives in the stock Colemak layout slot
 *    (`ENGLISH_US_COLEMAK` subtype; display string renamed below) and the
 *    QWERTY prime def (0x7f1707ec) is NOT touched — English (US) QWERTY
 *    stays stock and selectable. Split mode (stock split bodies), tablet
 *    Colemak (0x7f17073f), Dvorak and every other layout keep stock
 *    (v3 scope, see HALMAK.md).
 * 2. Key mapping + asterisk softkey: inside the same Colemak file's body
 *    view, an English `if` appended after the stock Colemak mapping include
 *    (`halmak_softkeys` for '*', then `halmak_key_mapping`) — scoped to the
 *    Colemak branch exactly where stock scopes its Colemak mapping, so it
 *    cannot affect QWERTY. The mapping points each Halmak position at the
 *    stock English softkey of that letter (softkeys of xml 0x7f170fd2 via
 *    the en-US lang_def 0x7f170555; the Colemak softkeys file 0x7f170f94
 *    defines only extras, letter softkeys come from lang_def as in stock
 *    Colemak), so the English language, dictionary, prediction,
 *    spell-check, voice and long-press popups are unchanged: the letter
 *    the user taps is the letter that is output, and prediction works on
 *    the output text as before.
 * 3. Display name: the layout-list string for the Colemak slot
 *    (0x7f141464, "Colemak", paired with `colemak` in array 0x7f030021)
 *    is renamed to the `layoutName` option value (default "Halmak").
 *
 * 4. v4 customizer: the three rows and the layout name are patch options
 *    (`topRow`/`homeRow`/`bottomRow`/`layoutName`, defaults = Halmak
 *    above). Options are validated before anything is written, and
 *    `halmak_key_mapping.xml` is generated from them at patch time
 *    instead of being a bundled file (same 5 state blocks, same order;
 *    letter softkey ids from the pinned build's English softkey
 *    inventory, expanded through [ResourceIds] like bundled XML).
 *
 * Since v2 the bottom function row is also Halmak-specific
 * (`halmak_bottom_row`, adapted from the stock shared layout 0x7f0e04f2):
 * visible order ?123 | Shift | globe | wide spacebar | Backspace | Enter,
 * matching the user's FUTO screenshot. Shift/backspace moved down from the
 * letters row into this row (ids `key_pos_shift`/`key_pos_del` unchanged,
 * so stock mappings still bind them); the emoji slot A02 keeps its stock
 * slot/semantics, while the A06/A08 punctuation slots flanking the spacebar
 * are removed entirely since v5 (no comma/period/slash/dot keys beside the
 * spacebar in any state). The symbols page, the optional number
 * row and the dictionary are unchanged.
 *
 * Gboard caches parsed keyboard definitions in its data, so an update of an
 * already installed patched app only shows the change after its data is
 * cleared; the depended-on defcache refresh patch handles that once.
 */

/** Phone body-layout selection of the Colemak prime keyboard (includes + body views). */
private const val XML_BODY_SELECTOR = 0x7f17073eL

/** Default phone body layout selected by the stock terminal `<else>` of the selector. */
private const val LAYOUT_STOCK_BODY = 0x7f0e02c5L

/** Layout-list display string of the Colemak slot (`colemak` in array 0x7f030021). */
private const val STRING_COLEMAK = 0x7f141464L

/** The English variants the patch applies to (same list as the twelvehouse precedent). */
private const val ENGLISH = "en|en-US|en-GB|en-CA|en-AU|en-IN|en-PH|en-ZA|en-NG|en-KE|en-IE|en-NZ|en-SG"

private const val DEFAULT_TOP_ROW = "wlrbzqudj"
private const val DEFAULT_HOME_ROW = "shnt*aeoi"
private const val DEFAULT_BOTTOM_ROW = "fmvcgpxky"
private const val DEFAULT_LAYOUT_NAME = "Halmak"

private const val BODY_LAYOUT = "halmak_body"
private const val LETTERS_ROWS_LAYOUT = "halmak_letters_rows"
private const val BOTTOM_ROW_LAYOUT = "halmak_bottom_row"
private const val SOFTKEYS_XML = "halmak_softkeys"
private const val KEY_MAPPING_XML = "halmak_key_mapping"

private val NEW_IDS = listOf(
    "halmak_key_asterisk",
)

@Suppress("unused")
val halmakPatch = patch(
    name = "Halmak layout (English board)",
    description = "Gives English its own Halmak layout in the Colemak slot " +
        "(Languages > English (US) > Layouts > Halmak): Halmak labels and outputs " +
        "(w l r b z q u d j / s h n t * a e o i / f m v c g p x k y), Shift/Backspace in the " +
        "bottom function row (?123 | Shift | globe | space | Backspace | Enter). " +
        "English (US) QWERTY stays stock and selectable; the English language, dictionary, " +
        "prediction, spell-check and voice stay stock, as do symbols and number row. " +
        "Customize with the topRow/homeRow/bottomRow/layoutName options (defaults = Halmak).",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(signatureCheckBypassPatch, keyboardDefCacheRefreshPatch)

    val topRow by stringOption(
        key = "topRow",
        default = "wlrbzqudj",
        title = "Top row",
        description = "Top letter row, 9 characters: letters a-z (any case) plus exactly one '*' " +
            "across all three rows. Default is Halmak.",
        required = true,
    )
    val homeRow by stringOption(
        key = "homeRow",
        default = "shnt*aeoi",
        title = "Home row",
        description = "Home letter row, 9 characters (letters a-z plus exactly one '*' overall). " +
            "Default is Halmak.",
        required = true,
    )
    val bottomRow by stringOption(
        key = "bottomRow",
        default = "fmvcgpxky",
        title = "Bottom row",
        description = "Bottom letter row, 9 characters (letters a-z plus exactly one '*' overall). " +
            "Default is Halmak.",
        required = true,
    )
    val layoutName by stringOption(
        key = "layoutName",
        default = "Halmak",
        title = "Layout name",
        description = "Name shown in Languages > English (US) > Layouts for this layout. " +
            "1-24 characters, no control or newline characters.",
        required = true,
    )

    execute {
        // Validate BEFORE writing anything: a bad layout fails the patch here,
        // with the offending row/character named, and no APK output is produced.
        val rows = listOf(
            "topRow" to parseRow("topRow", topRow ?: DEFAULT_TOP_ROW),
            "homeRow" to parseRow("homeRow", homeRow ?: DEFAULT_HOME_ROW),
            "bottomRow" to parseRow("bottomRow", bottomRow ?: DEFAULT_BOTTOM_ROW),
        )
        validateRows(rows)
        val layoutNameValue = validateLayoutName(layoutName ?: DEFAULT_LAYOUT_NAME)

        val ids = ResourceIds.read()

        addIds()
        writeBundled(ids, "$BODY_LAYOUT.xml", "res/layout/$BODY_LAYOUT.xml")
        writeBundled(ids, "$LETTERS_ROWS_LAYOUT.xml", "res/layout/$LETTERS_ROWS_LAYOUT.xml")
        writeBundled(ids, "$BOTTOM_ROW_LAYOUT.xml", "res/layout/$BOTTOM_ROW_LAYOUT.xml")
        writeBundled(ids, "$SOFTKEYS_XML.xml", "res/xml/$SOFTKEYS_XML.xml")
        // Generated (v4), written like bundled resources: reference placeholders
        // expanded through ResourceIds, then written via resourceFile(copy = false).
        val mappingText = ids.expand(generateKeyMapping(rows.map { it.second }))
        resourceFile("res/xml/$KEY_MAPPING_XML.xml", copy = false).apply {
            parentFile.mkdirs()
            writeText(mappingText, Charsets.UTF_8)
        }

        resourceXml(ids.path(XML_BODY_SELECTOR)).use { xml ->
            // Use the Halmak body for English on phones in normal mode: the stock layout is
            // the terminal <else> of the selection, so an <else_if> goes right before it.
            val stockLayout = ids.ref(LAYOUT_STOCK_BODY)
            val candidates = xml.elements("view").toList()
            val stockView = candidates.firstOrNull {
                it.attribute("layout") == stockLayout &&
                    it.parent?.tag == "else" &&
                    it.parent?.parent?.tag == "keyboard"
            } ?: error(
                "Stock Colemak body view ($stockLayout) not found. Views: " +
                    candidates.map { "${it.attribute("layout")} parent=${it.parent?.tag} grandparent=${it.parent?.parent?.tag}" },
            )
            val stockElse = stockView.parent!!
            // stockElse's parent is the <keyboard> element; insert the else_if into it at
            // the stock else's position so it is evaluated before the terminal else.
            val keyboard = stockElse.parent!!
            keyboard.insertChild(stockElse.index, "else_if") {
                setAttribute("language", ENGLISH)
                appendChild("view") {
                    setAttribute("layout", "@layout/$BODY_LAYOUT")
                    setAttribute("type", "body")
                }
            }

            // The mapping goes last in the Colemak body view so that it overrides the stock
            // Colemak one there (and only there: the QWERTY def 0x7f1707ec is untouched).
            val body = xml.elements("view").single { it.attribute("type") == "body" && it.children("include").isNotEmpty() }
            body.appendChild("if") {
                setAttribute("language", ENGLISH)
                appendChild("softkeys") { setAttribute("href", "@xml/$SOFTKEYS_XML") }
                appendChild("include") { setAttribute("href", "@xml/$KEY_MAPPING_XML") }
            }
        }

        // Rename the Colemak slot's display string to Halmak (single default-values
        // occurrence; the layout list pairs it with `colemak` in array 0x7f030021).
        // Values files are virtual in patcher 2.8.2: elements("string") finds nothing,
        // resourceFile paths do not exist on disk. The supported accessor is
        // ResourceXml.resourceOrNull(name) — the pattern official Morphe branding
        // patches use to set a string's text (morphe-patches
        // BaseCustomBrandingPatch.setAppNameResource). No locale values file carries
        // this string (verified in the pinned decode), so default-values edit suffices.
        resourceXml("res/values/strings.xml", copy = false).use { strings ->
            val name = ids.name(STRING_COLEMAK)
            // Values documents decode lazily in patcher 2.8.2: resourceOrNull misses the
            // existing string until decoded (verified on this build), and getText() on a
            // values string returns "". The upstream branding pattern is append-or-set;
            // the appended same-name string overrides on write. Proven by decoding the
            // patched APK afterwards (HALMAK.md section 7), not by old-text checks here.
            val node = strings.resourceOrNull(name)
                ?: strings.root.appendChild("string") { setAttribute("name", name) }
            node.text = layoutNameValue
        }
    }
}

/**
 * Parses one row option: spaces are removed, the result must be exactly 9
 * characters from [a-zA-Z*] (normalized to lowercase). Fails naming the row
 * and the offending character/length.
 */
private fun parseRow(key: String, raw: String): List<Char> {
    val compact = raw.replace(" ", "")
    require(compact.length == 9) {
        "Invalid $key \"$raw\": row must be exactly 9 characters after removing spaces (got ${compact.length})"
    }
    compact.forEachIndexed { index, char ->
        require(char == '*' || char in 'a'..'z' || char in 'A'..'Z') {
            "Invalid $key \"$raw\": character '$char' at position ${index + 1} is not a letter a-z or '*'"
        }
    }
    return compact.lowercase().toList()
}

/**
 * Cross-row validation: '*' exactly once overall; letters a-z each at most
 * once. 27 slots − 1 '*' = 26 letter slots, so uniqueness forces a full
 * alphabet permutation (checked explicitly for a clear message).
 */
private fun validateRows(rows: List<Pair<String, List<Char>>>) {
    val all = rows.flatMap { it.second }
    val stars = all.count { it == '*' }
    require(stars == 1) {
        "Invalid rows ${rows.joinToString { "${it.first}=\"${it.second.joinToString("")}\"" }}: " +
            "'*' must appear exactly once across all rows (found $stars)"
    }
    val letters = all.filter { it != '*' }
    val duplicate = letters.groupingBy { it }.eachCount().entries.firstOrNull { it.value > 1 }?.key
    require(duplicate == null) {
        val where = rows.first { duplicate in it.second }.first
        "Invalid $where: letter '$duplicate' appears more than once; each letter a-z may appear at most once"
    }
    val missing = ('a'..'z').filter { it !in letters }
    require(missing.isEmpty()) {
        "Invalid rows: missing letters ${missing.joinToString("")}; " +
            "with 9+9+9 slots and exactly one '*', the letters must be a full a-z permutation"
    }
}

private fun validateLayoutName(raw: String): String {
    require(raw.isNotEmpty()) { "Invalid layoutName: name must not be empty" }
    require(raw.length <= 24) { "Invalid layoutName \"$raw\": name must be at most 24 characters (got ${raw.length})" }
    val bad = raw.firstOrNull { it.isISOControl() }
    require(bad == null) {
        "Invalid layoutName \"$raw\": control/newline characters are not allowed (found " +
            "'${bad.toString().replace("\n", "\\n").replace("\r", "\\r")}' U+${bad?.code?.toString(16)?.uppercase()})"
    }
    return raw
}

/**
 * Letter → stock English softkey id (reference ids of the pinned build),
 * extracted 2026-12-11 from the en-US softkeys file `xml 0x7f170fd2` in the
 * decoded 18.6.3.1002251336-release-arm64-v8a (scratch decode; inventory
 * cross-checked against the stock QWERTY mapping `xml 0x7f170e30`).
 */
private val LOWERCASE_SOFTKEY_IDS = mapOf(
        'a' to 0x7f0b18b7L, 'b' to 0x7f0b18c7L, 'c' to 0x7f0b18ccL, 'd' to 0x7f0b18daL,
        'e' to 0x7f0b18e8L, 'f' to 0x7f0b18feL, 'g' to 0x7f0b1902L, 'h' to 0x7f0b1911L,
        'i' to 0x7f0b1917L, 'j' to 0x7f0b1928L, 'k' to 0x7f0b192cL, 'l' to 0x7f0b1934L,
        'm' to 0x7f0b1941L, 'n' to 0x7f0b1948L, 'o' to 0x7f0b1954L, 'p' to 0x7f0b196aL,
        'q' to 0x7f0b1971L, 'r' to 0x7f0b1975L, 's' to 0x7f0b1980L, 't' to 0x7f0b19a8L,
        'u' to 0x7f0b19c9L, 'v' to 0x7f0b19deL, 'w' to 0x7f0b19e1L, 'x' to 0x7f0b19e6L,
        'y' to 0x7f0b19e9L, 'z' to 0x7f0b19f0L,
)
private val UPPERCASE_SOFTKEY_IDS = mapOf(
        'A' to 0x7f0b17daL, 'B' to 0x7f0b17e9L, 'C' to 0x7f0b17ebL, 'D' to 0x7f0b17f2L,
        'E' to 0x7f0b17f6L, 'F' to 0x7f0b1809L, 'G' to 0x7f0b180bL, 'H' to 0x7f0b1816L,
        'I' to 0x7f0b181bL, 'J' to 0x7f0b182cL, 'K' to 0x7f0b182eL, 'L' to 0x7f0b1832L,
        'M' to 0x7f0b1836L, 'N' to 0x7f0b183aL, 'O' to 0x7f0b1843L, 'P' to 0x7f0b1858L,
        'Q' to 0x7f0b185aL, 'R' to 0x7f0b185bL, 'S' to 0x7f0b1860L, 'T' to 0x7f0b1869L,
        'U' to 0x7f0b1873L, 'V' to 0x7f0b1886L, 'W' to 0x7f0b1888L, 'X' to 0x7f0b188bL,
        'Y' to 0x7f0b188cL, 'Z' to 0x7f0b1890L,
)

/**
 * Generates `halmak_key_mapping.xml` from the validated rows, mirroring the
 * former bundled file exactly: 5 state blocks (default lowercase,
 * SHIFT,CAPS, CAPS+SHIFT, email/URI lowercase), 27 mappings each in
 * D01-D09/C01-C09/B01-B09 order. Letter refs are `{{0x…}}` placeholders for
 * [ResourceIds.expand] (same scheme as bundled XML); '*' is the literal
 * `@id/halmak_key_asterisk` softkey in every state.
 */
private fun generateKeyMapping(rows: List<List<Char>>): String {
    val blocks = listOf(
        null to false,
        "SHIFT,CAPS" to true,
        "CAPS+SHIFT" to true,
        "INPUT_TYPE_EMAIL_ADDRESS" to false,
        "INPUT_TYPE_URI" to false,
    )
    val prefixes = listOf('D', 'C', 'B')
    val sb = StringBuilder()
    sb.appendLine("""<?xml version="1.0" encoding="utf-8"?>""")
    sb.appendLine("<!-- Generated by HalmakPatch from the topRow/homeRow/bottomRow options.")
    sb.appendLine("     Appended last (English only) in the Colemak body view of xml 0x7f17073e,")
    sb.appendLine("     so it wins over the stock Colemak mapping there; QWERTY is untouched.")
    sb.appendLine("     Letter softkey refs are stock English softkey ids (pinned build reference")
    sb.appendLine("     ids, expanded via ResourceIds); '*' is the literal asterisk softkey. -->")
    sb.appendLine("<framework>")
    for ((state, upper) in blocks) {
        if (state == null) sb.appendLine("    <key_mapping>") else sb.appendLine("    <key_mapping state=\"$state\">")
        rows.forEachIndexed { rowIndex, row ->
            row.forEachIndexed { colIndex, char ->
                val view = "${prefixes[rowIndex]}0${colIndex + 1}"
                val key = if (char == '*') {
                    "@id/halmak_key_asterisk"
                } else if (upper) {
                    "{{0x${UPPERCASE_SOFTKEY_IDS.getValue(char.uppercaseChar()).toString(16)}}}"
                } else {
                    "{{0x${LOWERCASE_SOFTKEY_IDS.getValue(char).toString(16)}}}"
                }
                sb.appendLine("        <mapping key_id=\"$key\" view_id=\"@id/$view\" />")
            }
        }
        sb.appendLine("    </key_mapping>")
    }
    sb.appendLine("</framework>")
    return sb.toString()
}

private fun addIds() {
    resourceXml("res/values/ids.xml", copy = false).use { xml ->
        NEW_IDS.forEach { name ->
            xml.root.appendChild("item") {
                setAttribute("type", "id")
                setAttribute("name", name)
            }
        }
    }
}
