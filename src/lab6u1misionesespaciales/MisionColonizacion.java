package lab6u1misionesespaciales;

/**
 * Clase que representa una misión de colonización.
 *
 * Hereda de MisionesEspaciales y agrega el atributo número de colonos, el cual
 * influye en el costo total.
 *
 * Implementa la interfaz Autoreparable, lo que significa que esta misión puede
 * realizar autoreparaciones, pero no transmite datos.
 *
 * @author Leonardo
 */
public class MisionColonizacion extends MisionesEspaciales implements Autoreparable {

    // Número de colonos que participarán en la misión
    private int numColonos;

    // Constructor que inicializa los datos generales y el número de colonos
    public MisionColonizacion(String nombre, double duracionDias, double distanciaKm, String destino, int numColonos) {
        super(nombre, duracionDias, distanciaKm, destino);
        this.numColonos = numColonos;
    }

    // Calcula el costo total considerando:
    // costo base (distancia + duración) más el costo por cada colono
    @Override
    public double calcularCostoOperacion() {
        double costo = (getDuracionDias() * 500000) + (getDistanciaKm() * 100000);
        return (numColonos * 100000) + costo;
    }

    // Muestra la información completa de la misión
    @Override
    public void mostrarDetalles() {
        System.out.println("Costo total de la mision: " + calcularCostoOperacion());
        System.out.println("\nNombre de la mision: " + getNombre());
        System.out.println("Duracion en dias: " + getDuracionDias());
        System.out.println("Distancia en KM: " + getDistanciaKm());
        System.out.println("Destino: " + getDestino());
        System.out.println("Numero de Colonos: " + numColonos);
        System.out.println("Autoreparacion: " + ejecutarAutoreparacion());
    }

    // Implementación del comportamiento de autoreparación
    @Override
    public String ejecutarAutoreparacion() {
        return "Efectua Autoreparacion";
    }
}