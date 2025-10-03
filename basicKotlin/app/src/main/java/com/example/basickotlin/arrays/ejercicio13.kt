package com.example.basickotlin.arrays

/*
Crea un array de 5 posiciones con valores null (arrayOfNulls<String>(5)).
Rellena los valores en un for con los nombres de los días de la semana (de lunes a viernes).
Muestra el array final.
 */
fun main() {
    val dias = arrayOfNulls<String>(5)
    val nombresDias = listOf("lunes", "martes", "miércoles", "jueves", "viernes")

    for (i in dias.indices) {
        dias[i] = nombresDias[i]
    }

    println(dias.joinToString())
}