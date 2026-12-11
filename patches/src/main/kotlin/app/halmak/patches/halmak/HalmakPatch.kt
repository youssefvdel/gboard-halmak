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
 * 1. Body selection (xml 0x7f1707ec, the phone body selector of the QWERTY
 *    prime merge def 0x7f1707eb): an `else_if` for English selects the new
 *    `halmak_body` layout on phones in normal mode, inserted right before
 *    the stock `<else>` that selects the stock body (0x7f0e03a5). Split mode
 *    and tablet bodies keep the stock layouts (v1 scope, see HALMAK.md).
 * 2. Key mapping + asterisk softkey: inside the same file's body view, an
 *    English `if` appended after the stock QWERTY mapping include
 *    (`halmak_softkeys` for '*', then `halmak_key_mapping`). The mapping
 *    points each Halmak position at the stock English softkey of that letter
 *    (softkeys of xml 0x7f170fd2 via the en-US lang_def 0x7f170555), so the
 *    English language, dictionary, prediction, spell-check, voice and
 *    long-press popups are unchanged: the letter the user taps is the letter
 *    that is output, and prediction works on the output text as before.
 *
 * The bottom function row (shared layout 0x7f0e04f2: ?123, globe, space,
 * enter), the symbols page, the optional number row and shift/backspace
 * (position ids `key_pos_shift`/`key_pos_del`, kept in the new body) are
 * stock and unchanged.
 *
 * Gboard caches parsed keyboard definitions in its data, so an update of an
 * already installed patched app only shows the change after its data is
 * cleared; the depended-on defcache refresh patch handles that once.
 */

/** Phone body-layout selection of the QWERTY prime keyboard (includes + body views). */
private const val XML_BODY_SELECTOR = 0x7f1707ecL

/** Default phone body layout selected by the stock terminal `<else>` of the selector. */
private const val LAYOUT_STOCK_BODY = 0x7f0e03a5L

/** The English variants the patch applies to (same list as the twelvehouse precedent). */
private const val ENGLISH = "en|en-US|en-GB|en-CA|en-AU|en-IN|en-PH|en-ZA|en-NG|en-KE|en-IE|en-NZ|en-SG"

private const val BODY_LAYOUT = "halmak_body"
private const val LETTERS_ROWS_LAYOUT = "halmak_letters_rows"
private const val SOFTKEYS_XML = "halmak_softkeys"
private const val KEY_MAPPING_XML = "halmak_key_mapping"

private val NEW_IDS = listOf(
    "halmak_key_asterisk",
)

@Suppress("unused")
val halmakPatch = patch(
    name = "Halmak layout (English board)",
    description = "Replaces the English letter board with the Halmak layout " +
        "(w l r b z q u d j / s h n t * a e o i / f m v c g p x k y). Labels and outputs are Halmak; " +
        "the English language, dictionary, prediction, spell-check and voice stay stock. " +
        "The bottom function row, symbols page and number row stay stock.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(signatureCheckBypassPatch, keyboardDefCacheRefreshPatch)

    execute {
        val ids = ResourceIds.read()

        addIds()
        writeBundled(ids, "$BODY_LAYOUT.xml", "res/layout/$BODY_LAYOUT.xml")
        writeBundled(ids, "$LETTERS_ROWS_LAYOUT.xml", "res/layout/$LETTERS_ROWS_LAYOUT.xml")
        writeBundled(ids, "$SOFTKEYS_XML.xml", "res/xml/$SOFTKEYS_XML.xml")
        writeBundled(ids, "$KEY_MAPPING_XML.xml", "res/xml/$KEY_MAPPING_XML.xml")

        resourceXml(ids.path(XML_BODY_SELECTOR)).use { xml ->
            // Use the Halmak body for English on phones in normal mode: the stock layout is
            // the terminal <else> of the selection, so an <else_if> goes right before it.
            val stockLayout = ids.ref(LAYOUT_STOCK_BODY)
            val stockElse = xml.elements("view")
                .single {
                    it.attribute("layout") == stockLayout &&
                        it.parent?.tag == "else" &&
                        it.parent?.parent?.tag == "keyboard"
                }
                .parent!!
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

            // The mapping goes last in the body view so that it overrides the stock QWERTY one.
            val body = xml.elements("view").single { it.attribute("type") == "body" && it.children("include").isNotEmpty() }
            body.appendChild("if") {
                setAttribute("language", ENGLISH)
                appendChild("softkeys") { setAttribute("href", "@xml/$SOFTKEYS_XML") }
                appendChild("include") { setAttribute("href", "@xml/$KEY_MAPPING_XML") }
            }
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
