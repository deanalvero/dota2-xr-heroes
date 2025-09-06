package io.github.deanalvero.dota2.xr.heroes.data

object UrlConstants {
    private const val ABILITY_IMAGE_URL = ""

    fun abilityImageUrl(name: String): String {
        return "$ABILITY_IMAGE_URL$name.png"
    }
}
