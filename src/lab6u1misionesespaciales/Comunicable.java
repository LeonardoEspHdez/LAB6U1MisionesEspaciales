package lab6u1misionesespaciales;

/**
 * Interfaz que define la capacidad de transmitir datos.
 *
 * Las clases que implementen esta interfaz deberán proporcionar su propia
 * implementación del método transmitirDatos().
 *
 * Se utiliza para aplicar polimorfismo y separar comportamientos específicos de
 * comunicación dentro del sistema.
 *
 * @author Leonardo
 */
public interface Comunicable {

    // Método que representa la acción de transmitir datos
    String transmitirDatos();
}