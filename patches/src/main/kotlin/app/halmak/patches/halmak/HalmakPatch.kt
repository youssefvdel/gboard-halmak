package app.halmak.patches.halmak

import app.halmak.patches.defcache.keyboardDefCacheRefreshPatch
import app.halmak.patches.shared.Constants.COMPATIBILITY_GBOARD
import app.halmak.patches.shared.ResourceIds
import app.halmak.patches.shared.writeBundled
import app.halmak.patches.signature.signatureCheckBypassPatch
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml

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
 *    is renamed to "Halmak" in the default values.
 *
 * Since v2 the bottom function row is also Halmak-specific
 * (`halmak_bottom_row`, adapted from the stock shared layout 0x7f0e04f2):
 * visible order ?123 | Shift | globe | wide spacebar | Backspace | Enter,
 * matching the user's FUTO screenshot. Shift/backspace moved down from the
 * letters row into this row (ids `key_pos_shift`/`key_pos_del` unchanged,
 * so stock mappings still bind them); hidden stock placeholders A02/A06/A08
 * keep their stock slots/semantics. The symbols page, the optional number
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
        "prediction, spell-check and voice stay stock, as do symbols and number row.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(signatureCheckBypassPatch, keyboardDefCacheRefreshPatch)

    execute {
        val ids = ResourceIds.read()

        addIds()
        writeBundled(ids, "$BODY_LAYOUT.xml", "res/layout/$BODY_LAYOUT.xml")
        writeBundled(ids, "$LETTERS_ROWS_LAYOUT.xml", "res/layout/$LETTERS_ROWS_LAYOUT.xml")
        writeBundled(ids, "$BOTTOM_ROW_LAYOUT.xml", "res/layout/$BOTTOM_ROW_LAYOUT.xml")
        writeBundled(ids, "$SOFTKEYS_XML.xml", "res/xml/$SOFTKEYS_XML.xml")
        writeBundled(ids, "$KEY_MAPPING_XML.xml", "res/xml/$KEY_MAPPING_XML.xml")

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
            node.text = "Halmak"
        }
    }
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
