package com.example.basickotlin.arrays

/*
Crea un array con las letras 'a', 'b', 'c', 'd'.
Cambia la letra en la posición 2 por 'z' y vuelve a mostrar el array.
 */
fun main() {
    val letras = arrayOf('a', 'b', 'c', 'd')
    letras[2] = 'z'  // modificamos el elemento en índice 2
    println(letras.joinToString()) // a, b, z, d
}