package io.github.deanalvero.dota2.xr.heroes.ui.hero

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.xr.compose.subspace.ExperimentalSpatialGltfModelApi
import androidx.xr.compose.subspace.SpatialGltfModelSource
import androidx.xr.compose.subspace.SpatialGltfModelStatus
import androidx.xr.compose.subspace.rememberSpatialGltfModelState
import java.nio.file.Path
import java.nio.file.Paths

private val HeroModelPath: Path = Paths.get("models", "meepo.glb")

@OptIn(ExperimentalSpatialGltfModelApi::class)
@Composable
fun HeroModelContent(
    modifier: Modifier = Modifier,
    path: Path = HeroModelPath
) {
    var transform by remember { mutableStateOf(HeroModelTransform()) }

    val modelSource = remember { SpatialGltfModelSource.fromPath(path) }
    val modelState = rememberSpatialGltfModelState(source = modelSource)

    Box(modifier = modifier.fillMaxSize()) {
        HeroModelControlsContent(
            transform = transform,
            onTransformChange = { transform = it },
        )

        val status = modelState.status
        if (status is SpatialGltfModelStatus.Failed) {
            Text(
                text = "Unable to load hero model: ${status.exception.message}",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp),
            )
        }

        Box(
            modifier = Modifier.matchParentSize(),
            contentAlignment = Alignment.Center,
        ) {
            HeroModelRendererContent(
                modelState = modelState,
                transform = transform,
            )
        }
    }
}
