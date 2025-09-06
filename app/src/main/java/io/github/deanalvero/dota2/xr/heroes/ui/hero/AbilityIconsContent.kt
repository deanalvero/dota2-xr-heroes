package io.github.deanalvero.dota2.xr.heroes.ui.hero

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.DefaultAlpha
import coil3.compose.AsyncImage
import io.github.deanalvero.dota2.xr.heroes.data.UrlConstants
import io.github.deanalvero.dota2.xr.heroes.data.model.Ability

@Composable
fun AbilityIconsContent(
    abilities: List<Ability>,
    selectedAbility: Ability,
    onSelectAbility: (Ability) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center
    ) {
        abilities.forEach {
            AsyncImage(
                model = UrlConstants.abilityImageUrl(name = it.name),
                contentDescription = null,
                modifier = Modifier.clickable {
                    onSelectAbility.invoke(it)
                },
                alpha = if (selectedAbility == it) {
                    DefaultAlpha
                } else {
                    0.5f
                }
            )
        }
    }
}