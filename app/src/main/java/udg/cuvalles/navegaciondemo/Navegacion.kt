package udg.cuvalles.navegaciondemo

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun Navegacion(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "inicio",
        modifier = modifier
    ) {

        composable("inicio") {

            PantallaInicio(
                onContinuar = { nombre, carrera ->

                    navController.navigate(
                        "datos/${Uri.encode(nombre)}/${Uri.encode(carrera)}"
                    )

                }
            )
        }

        composable(
            route = "datos/{nombre}/{carrera}",
            arguments = listOf(
                navArgument("nombre") {
                    type = NavType.StringType
                },
                navArgument("carrera") {
                    type = NavType.StringType
                }
            )
        ) { entrada ->

            val nombre =
                entrada.arguments?.getString("nombre") ?: ""

            val carrera =
                entrada.arguments?.getString("carrera") ?: ""

            PantallaDatos(
                nombre = nombre,
                carrera = carrera,
                onRegresar = {
                    navController.popBackStack()
                },
                onConfirmar = {
                    navController.navigate(
                        "confirmacion/${Uri.encode(nombre)}"
                    )
                }
            )
        }

        composable(
            route = "confirmacion/{nombre}",
            arguments = listOf(
                navArgument("nombre") {
                    type = NavType.StringType
                }
            )
        ) { entrada ->

            val nombre =
                entrada.arguments?.getString("nombre") ?: ""

            PantallaConfirmacion(
                nombre = nombre,
                onInicio = {
                    navController.navigate("inicio") {
                        popUpTo("inicio") {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}