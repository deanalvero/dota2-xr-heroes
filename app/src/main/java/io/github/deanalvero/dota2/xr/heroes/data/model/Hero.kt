package io.github.deanalvero.dota2.xr.heroes.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Hero(
    val id: Int,
    val name: String,
    @SerialName("order_id")
    val orderId: Int,
    @SerialName("name_loc")
    val nameLoc: String,
    @SerialName("bio_loc")
    val bioLoc: String,
    @SerialName("hype_loc")
    val hypeLoc: String,
    @SerialName("npe_desc_loc")
    val npeDescLoc: String,
    val facets: List<Facet>,
    @SerialName("str_base")
    val strBase: Int,
    @SerialName("str_gain")
    val strGain: Double,
    @SerialName("agi_base")
    val agiBase: Int,
    @SerialName("agi_gain")
    val agiGain: Double,
    @SerialName("int_base")
    val intBase: Int,
    @SerialName("int_gain")
    val intGain: Double,
    @SerialName("primary_attr")
    val primaryAttr: Int,
    val complexity: Int,
    @SerialName("attack_capability")
    val attackCapability: Int,
    @SerialName("role_levels")
    val roleLevels: List<Int>,
    @SerialName("damage_min")
    val damageMin: Int,
    @SerialName("damage_max")
    val damageMax: Int,
    @SerialName("attack_rate")
    val attackRate: Double,
    @SerialName("attack_range")
    val attackRange: Int,
    @SerialName("projectile_speed")
    val projectileSpeed: Int,
    val armor: Double,
    @SerialName("magic_resistance")
    val magicResistance: Int,
    @SerialName("movement_speed")
    val movementSpeed: Int,
    @SerialName("turn_rate")
    val turnRate: Double,
    @SerialName("sight_range_day")
    val sightRangeDay: Int,
    @SerialName("sight_range_night")
    val sightRangeNight: Int,
    @SerialName("max_health")
    val maxHealth: Int,
    @SerialName("health_regen")
    val healthRegen: Double,
    @SerialName("max_mana")
    val maxMana: Int,
    @SerialName("mana_regen")
    val manaRegen: Double,
    val abilities: List<Ability>,
    val talents: List<Talent>,
    @SerialName("facet_abilities")
    val facetAbilities: List<FacetAbility>
)
