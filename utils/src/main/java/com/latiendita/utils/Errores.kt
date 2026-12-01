package com.latiendita.utils

import kotlin.coroutines.cancellation.CancellationException

//Resultado de una operación: éxito con valor, o error con mensaje
sealed class Resultado<out T> {
    data class Exito<T>(val valor: T) : Resultado<T>()
    data class Error(val mensaje: String, val causa: Throwable? = null) : Resultado<Nothing>()
}

//Ejecuta un bloque suspendible y convierte cualquier excepción en Resultado.Error
suspend fun <T> ejecutarSeguro(bloque: suspend () -> T): Resultado<T> =
    try {
        Resultado.Exito(bloque())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Resultado.Error(e.message ?: "Error desconocido", e)
    }
