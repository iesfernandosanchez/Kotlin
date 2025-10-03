package com.example.basickotlin.arrays

/*
Crea un array arrayOf("lunes", "martes", "miércoles", "jueves", "viernes").
Invierte el orden de los elementos y muestra el array resultante.
 */
fun main() {
    val dias = arrayOf("lunes", "martes", "miércoles", "jueves", "viernes")
    val invertido = dias.reversedArray()
    println(invertido.joinToString())
}