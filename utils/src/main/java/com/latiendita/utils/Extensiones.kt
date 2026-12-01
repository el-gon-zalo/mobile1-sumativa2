package com.latiendita.utils

fun String.toIntSeguro(): Int? = trim().toIntOrNull()

//formateo: 10000 -> "$10.000"
fun Int.comoPesos(): String = "\$" + "%,d".format(this).replace(',', '.')
