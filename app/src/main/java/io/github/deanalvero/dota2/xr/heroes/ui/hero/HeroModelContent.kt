package io.github.deanalvero.dota2.xr.heroes.ui.hero

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun HeroModelContent() {
    var x by remember {
        mutableFloatStateOf(0f)
    }
    var y by remember {
        mutableFloatStateOf(0f)
    }
    var z by remember {
        mutableFloatStateOf(0f)
    }
    var pitch by remember {
        mutableFloatStateOf(0f)
    }
    var roll by remember {
        mutableFloatStateOf(0f)
    }
    var yaw by remember {
        mutableFloatStateOf(0f)
    }

    HeroModelControlsContent(
        x = x,
        onXChange = {
            x = it
        },
        y = y,
        onYChange = {
            y = it
        },
        z = z,
        onZChange = {
            z = it
        },
        pitch = pitch,
        onPitchChange = {
            pitch = it
        },
        yaw = yaw,
        onYawChange = {
            yaw = it
        },
        roll = roll,
        onRollChange = {
            roll = it
        }
    )
    HeroModelRendererContent(
        x = x,
        y = y,
        z = z,
        pitch = pitch,
        roll = roll,
        yaw = yaw
    )
}
