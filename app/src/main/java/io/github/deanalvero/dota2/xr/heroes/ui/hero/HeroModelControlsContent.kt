package io.github.deanalvero.dota2.xr.heroes.ui.hero

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HeroModelControlsContent(
    x: Float,
    onXChange: (Float) -> Unit,
    y: Float,
    onYChange: (Float) -> Unit,
    z: Float,
    onZChange: (Float) -> Unit,
    pitch: Float,
    onPitchChange: (Float) -> Unit,
    yaw: Float,
    onYawChange: (Float) -> Unit,
    roll: Float,
    onRollChange: (Float) -> Unit,
) {
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.padding(4.dp).weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Position", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(4.dp))

            Text("X: $x")
            Slider(
                value = x,
                onValueChange = onXChange,
                valueRange = -0.8f..0.8f
            )

            Text("Y: $y")
            Slider(
                value = y,
                onValueChange = onYChange,
                valueRange = -0.8f..0.8f
            )
            Text("Z: $z")
            Slider(
                value = z,
                onValueChange = onZChange,
                valueRange = -0.8f..0.8f
            )
        }

        Column(
            modifier = Modifier.padding(4.dp).weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Orientation", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(4.dp))

            Text("Pitch: ${pitch.toInt()}°")
            Slider(
                value = pitch,
                onValueChange = onPitchChange,
                valueRange = 0f..360f
            )

            Text("Yaw: ${yaw.toInt()}°")
            Slider(
                value = yaw,
                onValueChange = onYawChange,
                valueRange = 0f..360f
            )
            Text("Roll: ${roll.toInt()}°")
            Slider(
                value = roll,
                onValueChange = onRollChange,
                valueRange = 0f..360f
            )
        }
    }
}
