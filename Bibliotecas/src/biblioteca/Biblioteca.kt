package biblioteca

// Clase abstracta
abstract class Libro {
    abstract val titulo: String
    abstract val autor: String

    open fun descripcion() {
        println("Libro: $titulo, escrito por $autor")
    }
}
