package com.example.basickotlin.arrays

/*
Crea un array con los nombres ["Ana", "Luis", "Eva", "Pablo"].
Pide un nombre por teclado y comprueba si está en el array, mostrando un mensaje diferente según el resultado.
 */
fun main() {
    val nombres = arrayOf("Ana", "Luis", "Eva", "Pablo")
    print("Introduce un nombre: ")
    val nombre = readLine()

    if (nombre in nombres) {
        println("¡$nombre está en la lista!")
    } else {
        println("$nombre no está en la lista.")
    }
}