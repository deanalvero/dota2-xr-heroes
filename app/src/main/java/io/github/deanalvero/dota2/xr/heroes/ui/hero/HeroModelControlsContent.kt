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

private val PositionRange = -0.8f..0.8f
private val RotationRange = 0f..360f

@Composable
fun HeroModelControlsContent(
    transform: HeroModelTransform,
    onTransformChange: (HeroModelTransform) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .padding(4.dp)
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Position", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(4.dp))

            Text("X: ${transform.x}")
            Slider(
                value = transform.x,
                onValueChange = { onTransformChange(transform.copy(x = it)) },
                valueRange = PositionRange
            )

            Text("Y: ${transform.y}")
            Slider(
                value = transform.y,
                onValueChange = { onTransformChange(transform.copy(y = it)) },
                valueRange = PositionRange
            )

            Text("Z: ${transform.z}")
            Slider(
                value = transform.z,
                onValueChange = { onTransformChange(transform.copy(z = it)) },
                valueRange = PositionRange
            )
        }

        Column(
            modifier = Modifier
                .padding(4.dp)
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Orientation", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(4.dp))

            Text("Pitch: ${transform.pitch.toInt()}°")
            Slider(
                value = transform.pitch,
                onValueChange = { onTransformChange(transform.copy(pitch = it)) },
                valueRange = RotationRange
            )

            Text("Yaw: ${transform.yaw.toInt()}°")
            Slider(
                value = transform.yaw,
                onValueChange = { onTransformChange(transform.copy(yaw = it)) },
                valueRange = RotationRange
            )

            Text("Roll: ${transform.roll.toInt()}°")
            Slider(
                value = transform.roll,
                onValueChange = { onTransformChange(transform.copy(roll = it)) },
                valueRange = RotationRange
            )
        }
    }
}
