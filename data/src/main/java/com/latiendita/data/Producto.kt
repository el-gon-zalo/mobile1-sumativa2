package com.latiendita.data

enum class Categoria { ALIMENTO, MEDICAMENTO, JUGUETE, ACCESORIO }

open class Producto(
    val nombre: String,
    val precio: Int,
    var estado: String,
    val categoria: Categoria,
    var stock: Int
) {
    // Mismo producto si coinciden nombre y categoría
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Producto) return false
        return nombre == other.nombre && categoria == other.categoria
    }

    override fun hashCode(): Int = 31 * nombre.hashCode() + categoria.hashCode()

    fun atributos(): String =
        "Nombre: $nombre\nPrecio: $precio\nEstado: $estado\nCategoría: $categoria\nStock: $stock"
}

@Promocionable(descuento = 5, descripcion = "Promo Juguetes: 5% de descuento")
class JugueteDeGoma : Producto("Juguete de goma", 10000, "Disponible", Categoria.JUGUETE, 20)

@Promocionable(descuento = 10, descripcion = "Promo Pelotas: 10% de descuento")
class PelotaDeTenis : Producto("Pelota de tenis", 4000, "Disponible", Categoria.JUGUETE, 30)

@Promocionable(descuento = 8, descripcion = "Promo Antiparasitario: 8% de descuento")
class Antiparasitario : Producto("Antiparasitario", 5000, "Disponible", Categoria.MEDICAMENTO, 30)

// Reflection ligera de Java (no requiere kotlin-reflect, que es pesada en Android)
fun obtenerPromocion(producto: Producto): Promocionable? =
    producto.javaClass.getAnnotation(Promocionable::class.java)

fun esPromocionable(producto: Producto): Boolean = obtenerPromocion(producto) != null

fun filtrarPromocionables(productos: List<Producto>): List<Producto> =
    productos.filter { esPromocionable(it) }
