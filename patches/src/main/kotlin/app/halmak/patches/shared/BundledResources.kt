package app.halmak.patches.shared

import app.morphe.patcher.patch.resourceFile

/**
 * Writes an XML file bundled with the patches (under `/halmak/`) to [target]
 * in the APK, after expanding the `{{0x...}}` resource placeholders with [ids].
 *
 * Adapted from twelvehouse/gboard-ios-style-jp-en-morphe-patches (GPL-3.0),
 * whose `writeBundled` does the same for resources under `/gboardios/<dir>/`.
 */
fun writeBundled(
    ids: ResourceIds,
    bundled: String,
    target: String,
) {
    val text = ResourceIds::class.java.getResourceAsStream("/halmak/$bundled")
        ?.use { it.readBytes().toString(Charsets.UTF_8) }
        ?: error("Missing bundled resource $bundled")
    resourceFile(target, copy = false).apply {
        parentFile.mkdirs()
        writeText(ids.expand(text), Charsets.UTF_8)
    }
}
