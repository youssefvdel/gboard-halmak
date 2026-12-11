rootProject.name = "custom-gboard-halmak-patches"

pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
    }
}

plugins {
    id("software.morphe.patches") version "2.3.0"
}

// No extension project: the Halmak patch needs no bytecode extension (resource patch only,
// ported signature/defcache patches included). The template's optional Android extension
// would require a local Android SDK; it is omitted in this repo (see HALMAK.md).
