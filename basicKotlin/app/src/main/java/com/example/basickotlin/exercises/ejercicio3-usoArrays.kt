package com.example.holamundo

fun printList(l: List<Any>){

    print("Lista:")
    for (item in l){
        print(item)
        if(item != l.last()){
            print(",")
        }
    }

    print("\nLista 2:")

    l.forEachIndexed { index, item ->
        print(item)
    if(index != l.lastIndex){
        print(",")
    }
    }
    print("\n")
}

fun main(){
    val colores = arrayOf("Rojo","Verde")
    val coloresList = colores.toMutableList()
    coloresList.add("Rosa")

    printList(coloresList)
    coloresList.removeAt(0)
    printList(coloresList)

}