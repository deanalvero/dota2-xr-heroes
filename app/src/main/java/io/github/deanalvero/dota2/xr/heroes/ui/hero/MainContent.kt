package io.github.deanalvero.dota2.xr.heroes.ui.hero

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.fromHtml
import androidx.compose.ui.unit.dp
import androidx.core.text.HtmlCompat
import androidx.core.text.parseAsHtml
import io.github.deanalvero.dota2.xr.heroes.data.model.Ability
import io.github.deanalvero.dota2.xr.heroes.data.model.Hero

@Composable
fun MainContent(
    ability: Ability,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        Text(text = ability.nameLoc, style = MaterialTheme.typography.headlineLarge)
        Text(
            text = AnnotatedString.fromHtml(ability.descLoc),
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = ability.loreLoc,
            style = MaterialTheme.typography.bodySmall.copy(
                fontStyle = FontStyle.Italic
            )
        )
    }
}
