package io.github.deanalvero.dota2.xr.heroes.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SpecialValue(
    val name: String,
    @SerialName("values_float")
    val valuesFloat: List<Double>,
    @SerialName("is_percentage")
    val isPercentage: Boolean,
    @SerialName("heading_loc")
    val headingLoc: String,
    val bonuses: List<Bonus>,
    @SerialName("values_shard")
    val valuesShard: List<Double>,
    @SerialName("values_scepter")
    val valuesScepter: List<Double>,
    @SerialName("facet_bonus")
    val facetBonus: FacetBonus,
    @SerialName("required_facet")
    val requiredFacet: String
)
