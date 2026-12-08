package mx.edu.utez.sgchvmovil.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import mx.edu.utez.sgchvmovil.ui.screens.FotoScreen
import mx.edu.utez.sgchvmovil.ui.screens.LoginScreen
import mx.edu.utez.sgchvmovil.ui.screens.OrdenesScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen({ navController.navigate("ordenes") { popUpTo(0) } })
        }
        composable("ordenes") {
            OrdenesScreen(
                { folio -> navController.navigate("foto/$folio") },
                { navController.navigate("login") { popUpTo(0) } }
            )
        }
        composable(
            route = "foto/{folio}",
            arguments = listOf(navArgument("folio") { type = NavType.StringType })
        ) {
            val folio = it.arguments?.getString("folio") ?: ""
            FotoScreen(folio, { navController.navigate("ordenes") { popUpTo(0) } })
        }
    }
}
