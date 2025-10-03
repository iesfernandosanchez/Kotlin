fun main() {
    /*
        when simple con un valor fijo
        El uso más común, como un switch clásico.
    */
    val opcion = 2
    when (opcion) {
        1 -> println("Elegiste opción 1")
        2 -> println("Elegiste opción 2")
        3 -> println("Elegiste opción 3")
        else -> println("Opción no válida") //else es opcional, pero recomendable para manejar casos no contemplados.
    }

    /*
        Varios valores en la misma rama
        Puedes agrupar varios casos en un mismo bloque.
    */
    val dia = "Sábado"
    when (dia) {
        "Lunes", "Martes", "Miércoles", "Jueves", "Viernes" -> println("Es un día laborable")
        "Sábado", "Domingo" -> println("Es fin de semana")
        else -> println("Día desconocido")
    }

    /*
        Con rangos (in)
        Puedes verificar si un valor está en un rango (muy usado con números).
        in verifica pertenencia al rango. También puedes usar !in para negación.
     */
    val edad = 25
    when (edad) {
        in 0..12 -> println("Niño")
        in 13..17 -> println("Adolescente")
        in 18..64 -> println("Adulto")
        else -> println("Mayor")
    }

    /*
        Con tipos (is)
        Puedes usar when para comprobar el tipo de un objeto.
     */
    val dato: Any = 42
    when (dato) {
        is String -> println("Es un String de longitud ${dato.length}")
        is Int -> println("Es un Int: $dato")
        is Double -> println("Es un Double")
        else -> println("Tipo desconocido")
    }

    /*
        when sin argumento (condiciones booleanas)
        Esto es como un if-else if más limpio.
     */
    val temperatura = 30
    when {
        temperatura < 0 -> println("Congelado")
        temperatura in 0..15 -> println("Frío")
        temperatura in 16..25 -> println("Templado")
        else -> println("Calor")
    }

    /*
        when como expresión (devuelve un valor)
        when puede devolver un valor, igual que if.
     */
    val numero = 3
    val descripcion = when (numero) {
        1 -> "Uno"
        2 -> "Dos"
        3 -> "Tres"
        else -> "Desconocido"
    }
    println("Número en texto: $descripcion")

    /*
        Bloques de código en las ramas
        No estás limitado a una sola línea por caso.
     */
    val eleccion = 1
    when (eleccion) {
        1 -> {
            println("Opción 1 seleccionada")
            println("Haciendo algo especial...")
        }
        2 -> println("Opción 2")
        else -> println("Otra opción")
    }

    /*
        Combinando condiciones complejas
        Puedes mezclar valores, rangos y expresiones lógicas.
     */
    val x = 10
    when {
        x < 0 -> println("Negativo")
        x in 0..10 && x % 2 == 0 -> println("Entre 0 y 10 y par")
        x > 10 -> println("Mayor que 10")
    }
}
