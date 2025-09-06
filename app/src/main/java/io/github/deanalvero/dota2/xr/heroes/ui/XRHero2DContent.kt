package io.github.deanalvero.dota2.xr.heroes.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.deanalvero.dota2.xr.heroes.data.model.Hero
import io.github.deanalvero.dota2.xr.heroes.ui.hero.AbilityIconsContent
import io.github.deanalvero.dota2.xr.heroes.ui.hero.HistoryContent
import io.github.deanalvero.dota2.xr.heroes.ui.hero.MainContent
import io.github.deanalvero.dota2.xr.heroes.ui.hero.TitleContent

@SuppressLint("RestrictedApi")
@Composable
fun XRHero2DContent(hero: Hero, modifier: Modifier = Modifier, onRequestFullSpaceMode: () -> Unit) {
    var selectedAbility by remember {
        mutableStateOf(hero.abilities.first())
    }

    Surface(modifier = modifier) {
        LazyColumn(contentPadding = PaddingValues(24.dp)) {
            item {
                TitleContent(
                    hero = hero,
                    onRequestFullSpaceMode = onRequestFullSpaceMode,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    HistoryContent(hero = hero)
                }
            }

            item {
                AbilityIconsContent(
                    abilities = hero.abilities,
                    selectedAbility = selectedAbility,
                    onSelectAbility = {
                        selectedAbility = it
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                MainContent(ability = selectedAbility)
            }
        }
    }
}
