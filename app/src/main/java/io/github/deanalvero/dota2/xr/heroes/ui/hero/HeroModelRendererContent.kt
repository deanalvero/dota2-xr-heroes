package io.github.deanalvero.dota2.xr.heroes.ui.hero

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.xr.compose.platform.LocalSession
import androidx.xr.compose.spatial.PlanarEmbeddedSubspace
import androidx.xr.compose.subspace.ExperimentalSpatialGltfModelApi
import androidx.xr.compose.subspace.SpatialGltfModel
import androidx.xr.compose.subspace.SpatialGltfModelState
import androidx.xr.compose.subspace.draw.scale
import androidx.xr.compose.subspace.layout.SubspaceModifier
import androidx.xr.compose.subspace.layout.absoluteOffset
import androidx.xr.compose.subspace.layout.requiredSizeIn
import androidx.xr.compose.subspace.layout.rotate
import androidx.xr.scenecore.PixelDensity
import androidx.xr.scenecore.scene

@OptIn(ExperimentalSpatialGltfModelApi::class)
@Composable
fun HeroModelRendererContent(
    modelState: SpatialGltfModelState,
    transform: HeroModelTransform
) {
    val session = LocalSession.current ?: return
    val pixelDensity = session.scene.virtualPixelDensity
    val density = LocalDensity.current

    PlanarEmbeddedSubspace {
        SpatialGltfModel(
            state = modelState,
            modifier = SubspaceModifier
                .absoluteOffset(
                    x = transform.x.metersToDp(pixelDensity, density),
                    y = transform.y.metersToDp(pixelDensity, density),
                    z = transform.z.metersToDp(pixelDensity, density)
                )
                .rotate(pitch = transform.pitch, yaw = transform.yaw, roll = transform.roll)
                    .scale(transform.scale)
                    .requiredSizeIn(
                        maxWidth = Dp.Infinity,
                        maxHeight = Dp.Infinity,
                        maxDepth = Dp.Infinity
                    )
        )
    }
}

private fun Float.metersToDp(pixelDensity: PixelDensity, density: Density): Dp =
    with(density) { pixelDensity.convertMetersToPixels(this@metersToDp).toDp() }
