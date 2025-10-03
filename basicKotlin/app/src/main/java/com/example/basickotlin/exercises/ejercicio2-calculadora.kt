fun main(){
    println("introduce operador 1 de la suma")
    var op1 = readLine()!!.toDouble()
    println("introduce operador 2 de la suma")
    var op2 = readLine()!!.toDouble()

    println("introduce simbolo de la operacion: +,-,*,/")
    var operacion = readLine()
    val resultado = when(operacion){
        "+" -> sumar(op1,op2)
        "-" -> restar(op1,op2)
        "*" -> multiplicacion(op1,op2)
        "/" -> division(op1,op2)
        else->{
            println("operacion no válida")
            null
        }
    }
    println("El resultado de la suma es: "+ resultado)
}
fun sumar(a: Double , b: Double) : Double {
    return a+b
}
fun multiplicacion(a: Double , b: Double) : Double {
    return a*b
}
fun division(a: Double , b: Double) : Double {
    return a/b
}
fun restar(a: Double , b: Double) : Double {
    if(a>b){
        return a-b
    }else{
        return b-a
    }
}