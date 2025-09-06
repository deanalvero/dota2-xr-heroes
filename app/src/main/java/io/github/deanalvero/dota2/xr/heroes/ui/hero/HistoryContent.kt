package io.github.deanalvero.dota2.xr.heroes.ui.hero

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.deanalvero.dota2.xr.heroes.data.model.Hero

@Composable
fun HistoryContent(hero: Hero, modifier: Modifier = Modifier) {
    Text(text = hero.bioLoc, modifier = modifier)
}
