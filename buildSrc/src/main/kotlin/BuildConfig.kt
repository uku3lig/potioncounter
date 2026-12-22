object BuildConfig {
    const val MINECRAFT_VERSION: String = "26.4"
    const val FABRIC_LOADER_VERSION: String = "0.20.1"
    const val NEOFORGE_VERSION: String = "26.4.0.34-beta"
    const val UKULIB_VERSION: String = "2.3.0+26.4"

    const val MOD_VERSION: String = "1.12.1"

    const val MODRINTH_PROJECT_ID: String = "JzdjByS4"

    fun createVersionString(): String {
        return "$MOD_VERSION+mc$MINECRAFT_VERSION"
    }
}