fun main() {
    val letras :List<Char> = listOf('a','b','c')
    //val contieneLetra = letras.filter{ it.contains('h') } // No funciona
    var contieneLetra = letras.filter{ it == 'h' }
    val existeLetra = letras.contains('h')


    val palabras:List<String> = listOf("papa","mama")
    val contienePalabra = palabras.filter{it.contains("lola")}

    val dias:MutableList<String> = mutableListOf("Lunes","Martes")
    dias.add("Miercoles")
}
