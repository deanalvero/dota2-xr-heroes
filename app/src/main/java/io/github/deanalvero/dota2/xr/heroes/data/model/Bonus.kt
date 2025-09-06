package io.github.deanalvero.dota2.xr.heroes.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Bonus(
    val name: String,
    val value: Double,
    val operation: Int
)
