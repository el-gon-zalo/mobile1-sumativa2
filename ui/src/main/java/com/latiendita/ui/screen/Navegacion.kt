package com.latiendita.ui.screen

// Une las 3 pantallas con rutas

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.latiendita.ui.viewmodel.TiendaViewModel
import androidx.navigation.compose.currentBackStackEntryAsState

import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch

@Composable
fun Navegacion() {
    val navController = rememberNavController()
    val viewModel: TiendaViewModel = viewModel()
    val rutaActual = navController.currentBackStackEntryAsState().value?.destination?.route

    // Para snackbar
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun ir(ruta: String) {
        viewModel.limpiarMensaje()
        navController.navigate(ruta) { launchSingleTop = true }
    }

    fun volver() {
        viewModel.limpiarMensaje()
        navController.popBackStack()
    }


    //Fadings
    Scaffold(
        topBar = {
            BarraSuperior(
                rutaActual = rutaActual,
                clienteRegistrado = viewModel.cliente != null,
                irARegistro = { ir("registro") },
                irACatalogo = { ir("catalogo") },
                irAPedido = { ir("pedido") }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }   // NUEVO
    ) { padding ->
        NavHost(
            navController,
            startDestination = "registro",
            modifier = Modifier.padding(padding),
            enterTransition = { fadeIn(animationSpec = tween(500)) },
            exitTransition = { fadeOut(animationSpec = tween(800)) },
            popEnterTransition = { fadeIn(animationSpec = tween(500)) },
            popExitTransition = { fadeOut(animationSpec = tween(800)) }
        ) {
            composable(
                "registro",
                // al salir hacia el catálogo, se desvanece en 1,5 s
                exitTransition = {
                    if (targetState.destination.route == "catalogo") fadeOut(animationSpec = tween(1500))
                    else null // en los demás casos usa la animación general del NavHost
                }
            ) {
                RegistroScreen(viewModel, irACatalogo = {
                    ir("catalogo")
                    scope.launch { snackbarHostState.showSnackbar("Registro exitoso") }
                })
            }

            composable(
                "catalogo",
                // al llegar desde el registro, aparece en 1,5 s
                enterTransition = {
                    if (initialState.destination.route == "registro") fadeIn(animationSpec = tween(1500))
                    else null
                }
            ) { CatalogoScreen(viewModel, irAPedido = { ir("pedido") }) }


            composable("pedido") {
                PedidoScreen(viewModel,
                    volver = { volver() })
            }
        }
    }
}