package com.example.basickotlin.arrays

/*
Crea un array arrayOf("Kotlin", "Java", "C++").
Asigna el primer y segundo valor a dos variables con destructuring y muéstralas.
 */
fun main() {
    val lenguajes = arrayOf("Kotlin", "Java", "C++")
    val (primero, segundo) = lenguajes
    println("Primer lenguaje: $primero, Segundo lenguaje: $segundo")
}