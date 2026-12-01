package com.latiendita.data

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class Promocionable(
    val descuento: Int = 5,
    val descripcion: String = "Promoción especial"
)
