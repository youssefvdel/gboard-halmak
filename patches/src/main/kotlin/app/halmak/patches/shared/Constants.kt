package app.halmak.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

/**
 * Compatibility pins for the Halmak patch.
 *
 * Adapted from twelvehouse/gboard-ios-style-jp-en-morphe-patches (GPL-3.0):
 * same Gboard package, same arm64-v8a APK file type and the same Google
 * signing-certificate pins (SHA-256 digests recorded from
 * `apksigner verify --print-certs` by that project). Only the pinned target
 * version differs: the Halmak reference ids were extracted from
 * 18.6.3.1002251336-release-arm64-v8a (versionCode 176071766), decoded with
 * apktool 2.10.0 on 2026-12-11. Its signing certificate SHA-256 is
 * f0fd6c5b410f25cb25c3b53346c8972fae30f8ee7411df910480ad6b2d60db83.
 *
 * Each version maps to its resource-id table under `/halmak/ids/`, see
 * [ResourceIds]. Reference ids in the patches are those of 18.6.3; the
 * table for 18.6.3 is the identity mapping for the ids used.
 */
object Constants {
    const val GBOARD_PACKAGE_NAME = "com.google.android.inputmethod.latin"

    val GBOARD_VERSIONS: Map<String, String?> = linkedMapOf(
        "18.6.3.1002251336-release" to "18.6.3.1002251336-release",
    )

    private val GBOARD_SIGNATURES = setOf(
        "7ce83c1b71f3d572fed04c8d40c5cb10ff75e6d87d9df6fbd53f0468c2905053", // Android 13 and later
        "f0fd6c5b410f25cb25c3b53346c8972fae30f8ee7411df910480ad6b2d60db83", // Android 7 to 12
    )

    val COMPATIBILITY_GBOARD = Compatibility(
        name = "Gboard",
        packageName = GBOARD_PACKAGE_NAME,
        apkFileType = ApkFileType.APK,
        appIconColor = 0x1A73E8,
        signatures = GBOARD_SIGNATURES,
        targets = GBOARD_VERSIONS.keys.map { AppTarget(version = "$it-arm64-v8a") },
    )
}
