package com.example.biliotecaandroidstudionueva.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.biliotecaandroidstudionueva.ui.model.Reserva
import com.example.biliotecaandroidstudionueva.ui.screens.*

sealed class Screen(val route: String) {
    object MisReservas : Screen("mis_reservas")

    object DetalleReserva : Screen("detalle_reserva/{nombreLibro}/{fechaReserva}/{codigoReserva}") {
        fun createRoute(nombre: String, fecha: String, codigo: String): String {
            // Codificar parámetros para evitar errores con espacios o caracteres '/'
            val encodedNombre = Uri.encode(nombre)
            val encodedFecha = Uri.encode(fecha)
            val encodedCodigo = Uri.encode(codigo)
            return "detalle_reserva/$encodedNombre/$encodedFecha/$encodedCodigo"
        }
    }

    object RenovarReserva : Screen("renovar_reserva/{fechaActual}") {
        fun createRoute(fechaActual: String) = "renovar_reserva/${Uri.encode(fechaActual)}"
    }

    object RenovacionExitosa : Screen("renovacion_exitosa/{nuevaFecha}") {
        fun createRoute(nuevaFecha: String) = "renovacion_exitosa/${Uri.encode(nuevaFecha)}"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val reservaEstatica = Reserva()

    NavHost(
        navController = navController,
        startDestination = Screen.MisReservas.route
    ) {
        composable(Screen.MisReservas.route) {
            MisReservasScreen(
                reserva = reservaEstatica,
                onVerReserva = { nombre, fecha, codigo ->
                    navController.navigate(Screen.DetalleReserva.createRoute(nombre, fecha, codigo))
                }
            )
        }

        composable(
            route = Screen.DetalleReserva.route,
            arguments = listOf(
                navArgument("nombreLibro") { type = NavType.StringType },
                navArgument("fechaReserva") { type = NavType.StringType },
                navArgument("codigoReserva") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            // Decodificar los parámetros al recibirlos
            val nombre = Uri.decode(backStackEntry.arguments?.getString("nombreLibro") ?: "")
            val fecha = Uri.decode(backStackEntry.arguments?.getString("fechaReserva") ?: "")
            val codigo = Uri.decode(backStackEntry.arguments?.getString("codigoReserva") ?: "")

            DetalleReservaScreen(
                nombreLibro = nombre,
                fechaReserva = fecha,
                codigoReserva = codigo,
                onVolver = { navController.popBackStack() },
                onRenovar = { fechaActual ->
                    navController.navigate(Screen.RenovarReserva.createRoute(fechaActual))
                }
            )
        }

        composable(
            route = Screen.RenovarReserva.route,
            arguments = listOf(navArgument("fechaActual") { type = NavType.StringType })
        ) { backStackEntry ->
            val fechaActual = Uri.decode(backStackEntry.arguments?.getString("fechaActual") ?: "")

            RenovarReservaScreen(
                fechaActual = fechaActual,
                onVolver = { navController.popBackStack() },
                onConfirmar = { nuevaFecha ->
                    navController.navigate(Screen.RenovacionExitosa.createRoute(nuevaFecha))
                }
            )
        }

        composable(
            route = Screen.RenovacionExitosa.route,
            arguments = listOf(navArgument("nuevaFecha") { type = NavType.StringType })
        ) { backStackEntry ->
            val nuevaFecha = Uri.decode(backStackEntry.arguments?.getString("nuevaFecha") ?: "")

            RenovacionExitosaScreen(
                nuevaFecha = nuevaFecha,
                onVolverInicio = {
                    navController.popBackStack(Screen.MisReservas.route, inclusive = false)
                }
            )
        }
    }
}