package com.latiendita.data

import com.latiendita.utils.comoPesos
import java.time.LocalDate

//Total a pagar + lista de descuentos aplicados (para mostrar en la UI)

data class DetalleCosto(val total: Int, val descuentos: List<String>)

object CalculadoraCostos {

    fun esEventoNoviembre(hoy: LocalDate = LocalDate.now()): Boolean {
        val inicio = LocalDate.of(2026, 11, 1)
        val fin = LocalDate.of(2026, 11, 30)
        val rangoDeFechas = inicio..fin

        val hoy = LocalDate.now()

        return hoy in rangoDeFechas
    }

    fun calcular(productos: List<Producto>, hoy: LocalDate = LocalDate.now()): DetalleCosto {
        val avisos = mutableListOf<String>()
        var total = 0

        for (producto in productos) {
            val promo = obtenerPromocion(producto)
            if (promo != null) {
                val descuento = producto.precio * promo.descuento / 100
                total += producto.precio - descuento
                avisos += "${promo.descripcion} en ${producto.nombre} (-${descuento.comoPesos()})"
            } else {
                total += producto.precio
            }
        }

        if (productos.size >= 3) {
            total -= total / 10
            avisos += "Descuento del 10% por la compra de 3 o más productos."
        }

        if (esEventoNoviembre(hoy)) {
            total -= total * 15 / 100
            avisos += "Descuento del 15% por evento especial de Noviembre."
        }

        return DetalleCosto(total, avisos)
    }
}
