package com.latiendita.utils

/**
 * Validaciones reutilizables. Cada función devuelve null si el valor es válido
 * o un mensaje de error listo para mostrar en la interfaz.
 */
object Validadores {

    private val regexSoloLetras = Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ]+$")
    private val regexEmail = Regex("^[a-zA-Z0-9.\\-]+@[a-zA-Z]+\\.[a-zA-Z]+$")
    private val regexTelefono = Regex("^\\+569\\d{8}$")
    private val regexRut = Regex("^\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]$")
    private val regexMinimo4 = Regex("^.{4,}$")

    fun validarNombre(valor: String): String? =
        if (regexSoloLetras.matches(valor.trim())) null
        else "Use solo letras (sin espacios, números ni símbolos)."

    fun validarApellido(valor: String): String? = validarNombre(valor)

    fun validarRut(valor: String): String? {
        val rut = valor.trim()
        return when {
            !regexRut.matches(rut) -> "Use el formato 12.345.678-9 (con puntos y guion)."
            else -> null
        }
    }

    fun validarCorreo(valor: String): String? =
        if (regexEmail.matches(valor.trim())) null
        else "El texto no coincide con el formato de un correo estándar."

    fun validarTelefono(valor: String): String? =
        if (regexTelefono.matches(valor.trim())) null
        else "Debe comenzar con +569 y continuar con 8 dígitos."

    fun validarClave(valor: String): String? =
        if (regexMinimo4.matches(valor.trim())) null
        else "Debe contener al menos 4 caracteres."


}
