package io.github.deanalvero.dota2.xr.heroes.ui.hero

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.xr.compose.platform.LocalSession
import androidx.xr.compose.spatial.Subspace
import androidx.xr.compose.subspace.Volume
import androidx.xr.runtime.math.Pose
import androidx.xr.runtime.math.Quaternion
import androidx.xr.runtime.math.Vector3
import androidx.xr.scenecore.GltfModel
import androidx.xr.scenecore.GltfModelEntity
import kotlinx.coroutines.guava.await
import kotlinx.coroutines.launch

@Composable
fun HeroModelRendererContent(
    x: Float,
    y: Float,
    z: Float,
    pitch: Float,
    yaw: Float,
    roll: Float
) {
    val session = LocalSession.current!!
    val scope = rememberCoroutineScope()

    var gltfEntity by remember { mutableStateOf<GltfModelEntity?>(null) }

    val position = Vector3(x, y, z)
    val orientation = Quaternion.fromEulerAngles(pitch, yaw, roll)
    gltfEntity?.setPose(Pose(position, orientation))

    Subspace {
        Volume {
            scope.launch {
                val gltfModel = GltfModel.create(
                    session = session,
                    name = "models/meepo.glb"
                ).await()
                gltfEntity = GltfModelEntity.create(session, gltfModel)
                gltfEntity?.setParent(it)
                gltfEntity?.setScale(0.5f)
            }
        }
    }
}
