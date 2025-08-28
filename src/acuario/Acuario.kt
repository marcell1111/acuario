package acuario

import kotlin.math.PI

// Clase base
open class Acuario(
    open var largo: Int = 100,
    open var ancho: Int = 20,
    open var alto: Int = 40
) {

    // Propiedad volumen rectangular
    open var volumen: Int
        get() = (ancho * alto * largo) / 1000
        set(valor) {
            alto = (valor * 1000) / (ancho * largo)
        }

    // Propiedades adicionales
    open val forma: String = "rectángulo"
    open var agua: Double = 0.0
        get() = volumen * 0.9

    // Método de impresión
    open fun imprimirTamano() {
        println(forma)
        println("Ancho: $ancho cm " +
                "Largo: $largo cm " +
                "Alto: $alto cm ")
        println("Volumen: $volumen l Agua: $agua l (${agua / volumen * 100.0}% lleno)")
    }
}

// Subclase para tanque cilíndrico
class TanqueTorre(
    override var alto: Int,
    var diametro: Int
) : Acuario(alto = alto, ancho = diametro, largo = diametro) {

    // Sobrescribimos el volumen para fórmula cilíndrica
    override var volumen: Int
        get() = ( (ancho / 2.0) * (largo / 2.0) * alto / 1000 * PI ).toInt()
        set(valor) {
            alto = ((valor * 1000 / PI) / ((ancho / 2.0) * (largo / 2.0))).toInt()
        }

    // Agua: solo el 80% del volumen
    override var agua: Double = volumen * 0.8

    // Forma cilíndrica
    override val forma: String = "cilindro"
}
