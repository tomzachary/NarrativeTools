package com.wildeagle.narrativetools.feature.crusade.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.wildeagle.narrativetools.feature.battle.screens.BattleDetailScreen
import com.wildeagle.narrativetools.feature.battle.screens.CreateBattleScreen
import com.wildeagle.narrativetools.feature.crusade.screens.CrusadeDetailScreen
import com.wildeagle.narrativetools.feature.crusade.screens.CrusadeListScreen

@Composable
fun CrusadeNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "crusade_list") {
        composable("crusade_list") {
            CrusadeListScreen(
                onCrusadeClick = { crusadeId ->
                    navController.navigate("crusade_detail/$crusadeId")
                },
            )
        }
        composable(
            route = "crusade_detail/{crusadeId}",
            arguments = listOf(navArgument("crusadeId") { type = NavType.StringType }),
        ) { backStackEntry ->
            val crusadeId = backStackEntry.arguments?.getString("crusadeId") ?: ""
            CrusadeDetailScreen(
                onBack = { navController.popBackStack() },
                onCreateBattle = { navController.navigate("create_battle/$crusadeId") },
                onBattleClick = { battleId -> navController.navigate("battle_detail/$battleId") },
            )
        }
        composable(
            route = "create_battle/{crusadeId}",
            arguments = listOf(navArgument("crusadeId") { type = NavType.StringType }),
        ) {
            CreateBattleScreen(
                onBack = { navController.popBackStack() },
            )
        }
        composable(
            route = "battle_detail/{battleId}",
            arguments = listOf(navArgument("battleId") { type = NavType.StringType }),
        ) {
            BattleDetailScreen(
                onBack = { navController.popBackStack() },
            )
        }
    }
}
