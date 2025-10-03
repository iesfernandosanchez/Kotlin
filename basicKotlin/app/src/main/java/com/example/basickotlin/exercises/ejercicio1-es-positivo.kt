package com.example.basickotlin.exercises

/*
    Escribe un programa que lea un número y diga si es positivo, negativo o cero usando if-else if-else.
 */
fun main(){
    println("introduce un número")
    val numero = try {
                        readLine()?.toInt() ?: 0
                    } catch (e: NumberFormatException) {
                        0 // valor por defecto si no es un número
                    }
    if(numero > 0){
        println("Es positivo")
    }else if( numero == 0){
        println("Es zero")
    }else{
        println("Es negativo")
    }
}