package biblioteca

class Usuario(var nombre: String) {
    // getter/setter personalizados
    var librosPrestados: Int = 0
        get() = field
        set(value) {
            if (value >= 0) {
                field = value
            } else {
                println("No puedes tener un número negativo de libros prestados")
            }
        }

    init {
        println("Usuario creado: $nombre")
    }

    fun prestarLibro() {
        librosPrestados++
        println("$nombre ahora tiene $librosPrestados libros prestados")
    }

    fun devolverLibro() {
        if (librosPrestados > 0) {
            librosPrestados--
            println("$nombre devolvió un libro, ahora tiene $librosPrestados")
        } else {
            println("No hay libros para devolver")
        }
    }
}
