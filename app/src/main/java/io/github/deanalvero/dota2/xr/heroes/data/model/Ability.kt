package io.github.deanalvero.dota2.xr.heroes.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Ability(
    val id: Int,
    val name: String,
    @SerialName("name_loc")
    val nameLoc: String,
    @SerialName("desc_loc")
    val descLoc: String,
    @SerialName("lore_loc")
    val loreLoc: String,
    @SerialName("notes_loc")
    val notesLoc: List<String>,
    @SerialName("shard_loc")
    val shardLoc: String,
    @SerialName("scepter_loc")
    val scepterLoc: String,
    @SerialName("facets_loc")
    val facetsLoc: List<String>,
    val type: Int,
    val behavior: String,
    @SerialName("target_team")
    val targetTeam: Int,
    @SerialName("target_type")
    val targetType: Int,
    val flags: Int,
    val damage: Int,
    val immunity: Int,
    val dispellable: Int,
    @SerialName("max_level")
    val maxLevel: Int,
    @SerialName("cast_ranges")
    val castRanges: List<Int>,
    @SerialName("cast_points")
    val castPoints: List<Double>,
    @SerialName("channel_times")
    val channelTimes: List<Int>,
    val cooldowns: List<Double>,
    val durations: List<Int>,
    val damages: List<Int>,
    @SerialName("mana_costs")
    val manaCosts: List<Int>,
    @SerialName("gold_costs")
    val goldCosts: List<Int>,
    @SerialName("health_costs")
    val healthCosts: List<Int>,
    @SerialName("special_values")
    val specialValues: List<SpecialValue>,
    @SerialName("is_item")
    val isItem: Boolean,
    @SerialName("ability_has_scepter")
    val abilityHasScepter: Boolean,
    @SerialName("ability_has_shard")
    val abilityHasShard: Boolean,
    @SerialName("ability_is_granted_by_scepter")
    val abilityIsGrantedByScepter: Boolean,
    @SerialName("ability_is_granted_by_shard")
    val abilityIsGrantedByShard: Boolean,
    @SerialName("ability_is_innate")
    val abilityIsInnate: Boolean,
    @SerialName("item_cost")
    val itemCost: Int,
    @SerialName("item_initial_charges")
    val itemInitialCharges: Int,
    @SerialName("item_neutral_tier")
    val itemNeutralTier: Long,
    @SerialName("item_stock_max")
    val itemStockMax: Int,
    @SerialName("item_stock_time")
    val itemStockTime: Int,
    @SerialName("item_quality")
    val itemQuality: Int
)
