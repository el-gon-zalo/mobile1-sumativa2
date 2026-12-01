package com.latiendita.data

import java.time.LocalDate

class Pedido(
    val cliente: Cliente,
    val productos: MutableList<Producto> = mutableListOf()
) {
    companion object { const val MAX_PRODUCTOS = 100 }

    fun cantidadProductos(): Int = productos.size
    fun estaLleno(): Boolean = productos.size >= MAX_PRODUCTOS

    fun detalle(hoy: LocalDate = LocalDate.now()): DetalleCosto =
        CalculadoraCostos.calcular(productos, hoy)

    fun total(): Int = detalle().total


    operator fun plus(otro: Pedido): Pedido =
        Pedido(cliente, (productos + otro.productos).toMutableList())
}
