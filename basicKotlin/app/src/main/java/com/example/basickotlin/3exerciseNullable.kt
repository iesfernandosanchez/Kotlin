fun main() {
    /*
        Tipos no nulos por defecto
        En Kotlin, todas las variables son no nulas por defecto.
        Eso significa que no puedes asignarles null a menos que lo declares explícitamente.
     */
    var nombre: String = "Martín"
    // nombre = null ❌ Error de compilación



    /*
        Tipos nulos (?)
        Si quieres que una variable pueda ser null, debes añadir ? al tipo.
     */
    var apellido: String? = "Pérez"
    apellido = null // ✅ Esto sí es válido



    /*
        Operador de llamada segura (?.)
        Para evitar el NullPointerException, puedes usar ?..
        Si el valor es null, la expresión entera devuelve null.
     */
    val texto1: String? = null
    println(texto1?.length) // Imprime: null (no da error). Sin ?. daría error, porque intentarías acceder a length de un null.


    /*
        Operador Elvis (?:)
        Sirve para dar un valor por defecto si algo es null.
     */
    val texto2: String? = null
    val longitud = texto2?.length ?: 0 // “Si texto2?.length no es nulo, úsalo. Si es null, usa 0.”
    println(longitud) // Imprime: 0


    /*
        Operador de aserción (!!)
        Si tú garantizas que no será null, puedes usar !!.
        Si en realidad es null, crashea con un NullPointerException.
    */
    val texto3: String? = null
    println(texto3!!.length) // ❌ Peta en tiempo de ejecución. Úsalo solo cuando estés 100% seguro de que no es nulo.


    /*
        let para ejecutar código solo si no es nulo
        let ejecuta un bloque solo si la variable no es nula.
     */
    val texto4: String? = "Hola"
    texto4?.let { //Si texto4 fuera null, no se ejecutaría nada.
        println("El texto tiene ${it.length} caracteres")
    }


    /*
        Comparaciones con null
        Puedes comparar directamente con null.
     */
    val x: Int? = null
    if (x == null) {
        println("x es nulo")
    } else {
        println("x no es nulo")
    }
}
