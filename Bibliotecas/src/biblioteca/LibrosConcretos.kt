package biblioteca

// Libro Físico implementa AccionUsuario
class LibroFisico(
    override val titulo: String,
    override val autor: String,
    var paginas: Int
) : Libro(), AccionUsuario {

    override fun descripcion() {
        println("Libro Físico: $titulo de $autor con $paginas páginas")
    }

    override fun leer() {
        println("Pasando las páginas del libro $titulo...")
    }
}

// Libro Digital implementa AccionUsuario
class LibroDigital(
    override val titulo: String,
    override val autor: String,
    var tamañoMB: Double
) : Libro(), AccionUsuario {

    override fun descripcion() {
        println("E-Book: $titulo de $autor, tamaño $tamañoMB MB")
    }

    override fun leer() {
        println("Leyendo en la tablet el libro digital $titulo...")
    }
}
