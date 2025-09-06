package io.github.deanalvero.dota2.xr.heroes.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Facet(
    val color: Int,
    @SerialName("title_loc")
    val titleLoc: String,
    @SerialName("description_loc")
    val descriptionLoc: String,
    val name: String,
    val icon: String,
    @SerialName("gradient_id")
    val gradientId: Int,
    val index: Int
)
