package lab6u1misionesespaciales;

/**
 * Clase que representa una misión de investigación.
 *
 * Hereda de MisionesEspaciales y agrega los atributos número de experimentos y
 * número de científicos, los cuales influyen en el costo total.
 *
 * Implementa las interfaces Comunicable y Autoreparable, por lo que puede
 * transmitir datos y realizar autoreparaciones.
 *
 * @author Leonardo
 */
public class MisionInvestigacion extends MisionesEspaciales implements Comunicable, Autoreparable {

    // Número de experimentos realizados durante la misión
    private int numExperimentos;

    // Número de científicos que participan en la misión
    private int numCientificos;

    // Constructor que inicializa los datos generales y específicos de investigación
    public MisionInvestigacion(String nombre, double duracionDias, double distanciaKm, String destino, int numExperimentos, int numCientificos) {
        super(nombre, duracionDias, distanciaKm, destino);
        this.numExperimentos = numExperimentos;
        this.numCientificos = numCientificos;
    }

    // Calcula el costo total considerando:
    // costo base (distancia + duración) más el costo por experimentos y científicos
    @Override
    public double calcularCostoOperacion() {
        double costo = (getDuracionDias() * 500000) + (getDistanciaKm() * 100000);
        return (numExperimentos * 100000) + (numCientificos * 10000) + costo;
    }

    // Muestra la información completa de la misión
    @Override
    public void mostrarDetalles() {
        System.out.println("Costo total de la mision: " + calcularCostoOperacion());
        System.out.println("\nNombre de la mision: " + getNombre());
        System.out.println("Duracion en dias: " + getDuracionDias());
        System.out.println("Distancia en KM: " + getDistanciaKm());
        System.out.println("Destino: " + getDestino());
        System.out.println("Numero de Experimentos: " + numExperimentos);
        System.out.println("Numero de Cientificos: " + numCientificos);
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
}