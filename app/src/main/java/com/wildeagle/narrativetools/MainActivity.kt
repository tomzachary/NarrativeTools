package com.wildeagle.narrativetools

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import com.wildeagle.narrativetools.feature.crusade.navigation.CrusadeNavGraph
import com.wildeagle.narrativetools.ui.theme.NarrativeToolsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NarrativeToolsTheme {
                NarrativeToolsApp()
            }
        }
    }
}

@Composable
fun NarrativeToolsApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.CRUSADES) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = { Icon(it.icon, contentDescription = it.label) },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it },
                )
            }
        },
    ) {
        when (currentDestination) {
            AppDestinations.CRUSADES -> CrusadeNavGraph()
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    CRUSADES("Crusades", Icons.Default.Home),
}