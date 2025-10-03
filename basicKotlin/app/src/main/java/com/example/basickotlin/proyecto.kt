/*
Crear una agenda de contactos.
Un contacto constará de un nombre, un apellido, donde la combinación de ambos atributos sea única.
Un contacto tendrá un telefono, aunque este podrá repetirse para varios contactos
 */
fun muestraMenu(){
    println("1. Introduce un contacto nuevo")
    println("2. Muestra lista de contactos")
}

fun esperaOpcionMenu(): Int {
    return try{
        println("Introduce un de las opciones")
        readLine()?.toInt() ?: 0
    } catch (e: NumberFormatException) {
        0 // valor por defecto si no es un número
    }
}

fun pideNombre():String{
    var nombre: String? = null
    while(nombre==null){
        nombre = try{
            println("Introduce el nombre del contacto")
            readLine()?.toString() ?: null
        } catch (e: NumberFormatException) {
            null // valor por defecto si no es un número
        }
        if(nombre== null){
            println("El nombre introducido no es válido")
        }
    }
    return nombre
}

fun pideApellido():String{
    var apellido: String? = null
    while(apellido==null){
        apellido = try{
            println("Introduce el apellido del contacto")
            readLine()?.toString() ?: null
        } catch (e: NumberFormatException) {
            null // valor por defecto si no es un número
        }
        if(apellido== null){
            println("El apellido introducido no es válido")
        }
    }
    return apellido
}

fun pideTelefono():Int{
    var telefono: Int? = null
    while(telefono==null){
        telefono = try{
            println("Introduce el telefono del contacto")
            readLine()?.toInt() ?: null
        } catch (e: NumberFormatException) {
            null // valor por defecto si no es un número
        }
        if(telefono== null){
            println("El telefono introducido no es válido")
        }
    }
    return telefono
}

fun newContact(contactos: MutableList<Contact>): MutableList<Contact>{
    var itemContact:Contact = Contact(pideNombre(),pideApellido(), pideTelefono())
    contactos.add(itemContact)
    return contactos
}

fun showContacts(contactos: MutableList<Contact>){
    if(contactos.size!=0){
        for (itemContact in contactos) {
            println(itemContact)
        }
    }else{
        println("La agenda está vacia")
    }
}

class Contact{
    var nombre: String
    var apellido: String
    var telefono: Int

    constructor(n:String, a:String, t:Int){
        this.nombre = n;
        this.apellido = a;
        this.telefono = t;
    }

    override fun toString(): String {
        return "Nombre: "+this.nombre+"\n"+
                "Apellido: "+this.apellido+"\n"+
                "Telefono: "+this.telefono+"\n"
    }
}

fun main(){
    var contactos:MutableList<Contact> = mutableListOf();
    println("Agenda")
    var opcion:Int? = null
    while(true) {
        while (opcion == null) {
            muestraMenu()
            opcion = esperaOpcionMenu()
        }

        when (opcion) {
            1 -> contactos = newContact(contactos)
            2 -> showContacts(contactos)
            else ->{
                opcion = null
                println("La opcion no es válida")
            }
        }
        opcion= null
    }
}
