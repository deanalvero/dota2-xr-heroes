package io.github.deanalvero.dota2.xr.heroes.data.model

import kotlinx.serialization.Serializable

@Serializable
data class FacetAbility(
    val abilities: List<Int>
)
