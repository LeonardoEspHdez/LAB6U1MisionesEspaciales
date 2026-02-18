package lab6u1misionesespaciales;

/**
 * Interfaz que define la capacidad de realizar autoreparación.
 *
 * Las clases que implementen esta interfaz deberán proporcionar su propia
 * implementación del método ejecutarAutoreparacion().
 *
 * Permite agregar comportamiento opcional a las misiones, aplicando
 * polimorfismo mediante interfaces.
 *
 * @author Leonardo
 */
public interface Autoreparable {

    // Método que representa la acción de ejecutar una autoreparación
    String ejecutarAutoreparacion();
}