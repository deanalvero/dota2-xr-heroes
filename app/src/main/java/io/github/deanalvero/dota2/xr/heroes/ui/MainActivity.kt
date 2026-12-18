package io.github.deanalvero.dota2.xr.heroes.ui

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.lifecycleScope
import androidx.xr.compose.platform.LocalSpatialCapabilities
import androidx.xr.compose.platform.SpaceRequestResult
import androidx.xr.compose.platform.requestFullSpace
import androidx.xr.compose.platform.requestHomeSpace
import androidx.xr.compose.spatial.Subspace
import io.github.deanalvero.dota2.xr.heroes.R
import io.github.deanalvero.dota2.xr.heroes.data.model.Hero
import io.github.deanalvero.dota2.xr.heroes.ui.theme.Dota2XRHeroesTheme
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

private const val TAG = "MainActivity"
private const val HERO_DATA_ASSET = "herodata.json"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val meepo = readHeroesFromAssets().first()

        setContent {
            Dota2XRHeroesTheme {
                if (LocalSpatialCapabilities.current.isSpatialUiEnabled) {
                    Subspace {
                        XRHeroSpatialContent(
                            hero = meepo,
                            onRequestHomeSpaceMode = ::switchToHomeSpace
                        )
                    }
                } else {
                    XRHero2DContent(
                        hero = meepo,
                        modifier = Modifier.fillMaxSize(),
                        onRequestFullSpaceMode = ::switchToFullSpace
                    )
                }
            }
        }
    }

    private fun switchToFullSpace() {
        lifecycleScope.launch { requestFullSpace().logIfUnsuccessful(target = "Full Space") }
    }

    private fun switchToHomeSpace() {
        lifecycleScope.launch { requestHomeSpace().logIfUnsuccessful(target = "Home Space") }
    }

    private fun readHeroesFromAssets(): List<Hero> {
        val jsonString = assets.open(HERO_DATA_ASSET)
            .bufferedReader()
            .use { it.readText() }

        return Json.decodeFromString<List<Hero>>(jsonString)
    }
}

private fun SpaceRequestResult.logIfUnsuccessful(target: String) {
    when (this) {
        is SpaceRequestResult.Error -> Log.w(TAG, "Unable to switch to $target", cause)
        is SpaceRequestResult.Unsupported -> Log.i(TAG, "$target is not supported on this device")
        else -> Unit
    }
}

@Composable
fun FullSpaceModeIconButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    IconButton(onClick = onClick, modifier = modifier) {
        Icon(
            painter = painterResource(id = R.drawable.ic_full_space_mode_switch),
            contentDescription = stringResource(R.string.switch_to_full_space_mode)
        )
    }
}

@Composable
fun HomeSpaceModeIconButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    FilledTonalIconButton(onClick = onClick, modifier = modifier) {
        Icon(
            painter = painterResource(id = R.drawable.ic_home_space_mode_switch),
            contentDescription = stringResource(R.string.switch_to_home_space_mode)
        )
    }
}
