package io.github.deanalvero.dota2.xr.heroes.data.model

import kotlinx.serialization.Serializable

@Serializable
data class FacetBonus(
    val name: String,
    val values: List<Int>,
    val operation: Int
)
