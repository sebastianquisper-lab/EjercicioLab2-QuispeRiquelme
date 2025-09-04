
package biblioteca

fun main() {
    val usuario = Usuario("Sebastián")

    val fisico = LibroFisico("Cien Años de Soledad", "Gabriel García Márquez", 471)
    val digital = LibroDigital("El Quijote", "Cervantes", 5.4)

    println()
    fisico.descripcion()
    fisico.leer()

    println()
    digital.descripcion()
    digital.leer()

    println()
    usuario.prestarLibro()
    usuario.prestarLibro()
    usuario.devolverLibro()
}
