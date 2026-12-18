package io.github.deanalvero.dota2.xr.heroes.ui.hero

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.xr.compose.platform.LocalSpatialConfiguration
import io.github.deanalvero.dota2.xr.heroes.data.model.Hero
import io.github.deanalvero.dota2.xr.heroes.ui.FullSpaceModeIconButton

@Composable
fun TitleContent(hero: Hero, modifier: Modifier = Modifier, onRequestFullSpaceMode: (() -> Unit)? = null) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = hero.nameLoc, style = MaterialTheme.typography.displayLarge)
            if (onRequestFullSpaceMode != null && LocalSpatialConfiguration.current.hasXrSpatialFeature) {
                FullSpaceModeIconButton(
                    onClick = onRequestFullSpaceMode,
                )
            }
        }
        Text(text = hero.npeDescLoc, style = MaterialTheme.typography.titleLarge)
    }
}
