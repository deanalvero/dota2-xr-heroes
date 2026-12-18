package io.github.deanalvero.dota2.xr.heroes.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.xr.compose.spatial.Orbiter
import androidx.xr.compose.spatial.OrbiterDefaults
import androidx.xr.compose.spatial.OrbiterPosition
import androidx.xr.compose.subspace.SpatialColumn
import androidx.xr.compose.subspace.SpatialPanel
import androidx.xr.compose.subspace.SpatialRow
import androidx.xr.compose.subspace.SubspaceComposable
import androidx.xr.compose.subspace.layout.SpatialRoundedCornerShape
import androidx.xr.compose.subspace.layout.SubspaceModifier
import androidx.xr.compose.subspace.layout.height
import androidx.xr.compose.subspace.layout.movable
import androidx.xr.compose.subspace.layout.width
import androidx.xr.compose.unit.DpVolumeOffset
import io.github.deanalvero.dota2.xr.heroes.data.model.Hero
import io.github.deanalvero.dota2.xr.heroes.ui.hero.AbilityIconsContent
import io.github.deanalvero.dota2.xr.heroes.ui.hero.HeroModelContent
import io.github.deanalvero.dota2.xr.heroes.ui.hero.HistoryContent
import io.github.deanalvero.dota2.xr.heroes.ui.hero.MainContent
import io.github.deanalvero.dota2.xr.heroes.ui.hero.TitleContent

@Composable
@SubspaceComposable
fun XRHeroSpatialContent(hero: Hero, onRequestHomeSpaceMode: () -> Unit) {
    var selectedAbility by remember(hero) {
        mutableStateOf(hero.abilities.first())
    }

    Orbiter(
        position = OrbiterPosition.TopEnd(
            horizontalEdgeAlignment = OrbiterPosition.EdgeAlignment.Inside,
            verticalEdgeAlignment = OrbiterPosition.EdgeAlignment.Inside,
            offset = DpVolumeOffset(x = 0.dp, y = (-20).dp, z = OrbiterDefaults.Elevation),
        ),
        shape = SpatialRoundedCornerShape(CornerSize(28.dp))
    ) {
        HomeSpaceModeIconButton(
            onClick = onRequestHomeSpaceMode,
            modifier = Modifier.size(56.dp)
        )
    }

    SpatialColumn {
        SpatialPanel(SubspaceModifier.width(1280.dp)) {
            Surface {
                TitleContent(
                    hero = hero,
                    onRequestFullSpaceMode = null,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        SpatialRow {
            SpatialColumn {
                SpatialPanel(
                    SubspaceModifier.width(640.dp).height(400.dp).movable()
                ) {
                    Surface {
                        LazyColumn {
                            item {
                                HistoryContent(hero = hero, modifier = Modifier.padding(24.dp))
                            }
                        }
                    }
                }

                SpatialPanel(
                    SubspaceModifier.width(640.dp).height(400.dp).movable()
                ) {
                    Surface {
                        HeroModelContent()
                    }
                }
            }

            SpatialPanel(
                SubspaceModifier.width(640.dp).height(800.dp).movable()
            ) {
                Surface {
                    MainContent(
                        ability = selectedAbility,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(48.dp)
                    )
                }

                Orbiter(position = OrbiterPosition.BottomCenter()) {
                    AbilityIconsContent(
                        abilities = hero.abilities,
                        selectedAbility = selectedAbility,
                        onSelectAbility = {
                            selectedAbility = it
                        }
                    )
                }
            }
        }
    }
}
