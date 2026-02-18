package lab6u1misionesespaciales;

/**
 * Clase que representa una misión de exploración.
 *
 * Hereda de MisionesEspaciales y agrega el atributo nivel de dificultad, el
 * cual influye en el costo total.
 *
 * Implementa las interfaces Comunicable y Autoreparable, lo que significa que
 * esta misión puede transmitir datos y realizar autoreparaciones.
 *
 * @author Leonardo
 */
public class MisionExploracion extends MisionesEspaciales implements Comunicable, Autoreparable {

    // Nivel de dificultad del entorno (1-3)
    private int dificultad;

    // Constructor que inicializa los datos generales y la dificultad
    public MisionExploracion(String nombre, double duracionDias, double distanciaKm, String destino, int dificultad) {
        super(nombre, duracionDias, distanciaKm, destino);
        this.dificultad = dificultad;
    }

    // Calcula el costo total considerando:
    // costo base (distancia + duración) y costo adicional por dificultad
    @Override
    public double calcularCostoOperacion() {
        double costo = (getDuracionDias() * 500000) + (getDistanciaKm() * 100000);
        if (getDificultad() == 3) {
            return 80000 + costo;
        } else if (getDificultad() == 2) {
            return 50000 + costo;
        } else {
            return 30000 + costo;
        }
    }

    // Muestra la información completa de la misión
    @Override
    public void mostrarDetalles() {
        System.out.println("Costo total de la mision: " + calcularCostoOperacion());
        System.out.println("\nNombre de la mision: " + getNombre());
        System.out.println("Duracion en dias: " + getDuracionDias());
        System.out.println("Distancia en KM: " + getDistanciaKm());
        System.out.println("Destino: " + getDestino());
        System.out.println("Nivel de dificultad: " + getDificultad());
        System.out.println("Transmision: " + transmitirDatos());
        System.out.println("Autoreparacion: " + ejecutarAutoreparacion());
    }

    // Implementación del comportamiento de comunicación
    @Override
    public String transmitirDatos() {
        return "Transmite Datos";
    }

    // Implementación del comportamiento de autoreparación
    @Override
    public String ejecutarAutoreparacion() {
        return "Efectua Autoreparacion";
    }

    // Métodos getter y setter para el atributo dificultad
    /**
     * @return the dificultad
     */
    public int getDificultad() {
        return dificultad;
    }

    /**
     * @param dificultad the dificultad to set
     */
    public void setDificultad(int dificultad) {
        this.dificultad = dificultad;
    }
}