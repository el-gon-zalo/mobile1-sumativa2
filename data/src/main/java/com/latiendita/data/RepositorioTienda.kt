package com.latiendita.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

/** Base de datos de la tienda. */
class RepositorioTienda {

    private val catalogo: List<Producto> = listOf(
        JugueteDeGoma(),
        PelotaDeTenis(),
        Antiparasitario(),
        Producto("Antiinflamatorio", 3500, "Disponible", Categoria.MEDICAMENTO, 20),
        Producto("Bebedero", 8000, "Disponible", Categoria.ACCESORIO, 15),
        Producto("Plato", 3000, "Disponible", Categoria.ACCESORIO, 25),
        Producto("Master Cat 1kg", 6500, "Disponible", Categoria.ALIMENTO, 15),
        Producto("Master Dog 1kg", 6500, "Disponible", Categoria.ALIMENTO, 15)
    )

    fun obtenerCatalogo(): List<Producto> = catalogo

    /** Descuenta 1 de stock. Devuelve false si no hay unidades. Es suspend: simula una espera. */
    suspend fun reservarStock(producto: Producto): Boolean = withContext(Dispatchers.IO) {
        delay(800) // simula que consulta un servidor
        synchronized(this@RepositorioTienda) {
            if (producto.stock > 0) {
                producto.stock--
                producto.estado = "En Preparación"
                true
            } else false
        }
    }
}