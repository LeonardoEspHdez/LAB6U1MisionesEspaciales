package lab6u1misionesespaciales;

/**
 * Clase abstracta que representa una misión espacial general. Contiene los
 * atributos y comportamientos comunes a todas las misiones. No puede ser
 * instanciada directamente.
 *
 * @author Leonardo
 */
public abstract class MisionesEspaciales {

    // Atributos comunes a todas las misiones
    private String nombre;
    private double duracionDias;
    private double distanciaKm;
    private String destino;

    // Constructor que inicializa los datos básicos de la misión
    public MisionesEspaciales(String nombre, double duracionDias, double distanciaKm, String destino) {
        this.nombre = nombre;
        this.duracionDias = duracionDias;
        this.distanciaKm = distanciaKm;
        this.destino = destino;
    }

    // Métodos abstractos que obligan a las subclases
    // a definir su propia forma de calcular costo y mostrar detalles
    public abstract double calcularCostoOperacion();

    public abstract void mostrarDetalles();

    // Métodos comunes para todas las misiones
    // Muestran mensajes de inicio y finalización
    public void iniciarMision() {
        System.out.println("La mision: " + getNombre() + " con destino a " + getDestino() + " ha sido iniciada.");
    }

    public void finalizarMision() {
        System.out.println("La mision: " + getNombre() + " ha sido finalizada.");
    }

    // Métodos getter y setter para acceder y modificar los atributos
    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the duracionDias
     */
    public double getDuracionDias() {
        return duracionDias;
    }

    /**
     * @param duracionDias the duracionDias to set
     */
    public void setDuracionDias(double duracionDias) {
        this.duracionDias = duracionDias;
    }

    /**
     * @return the distanciaKm
     */
    public double getDistanciaKm() {
        return distanciaKm;
    }

    /**
     * @param distanciaKm the distanciaKm to set
     */
    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    /**
     * @return the destino
     */
    public String getDestino() {
        return destino;
    }

    /**
     * @param destino the destino to set
     */
    public void setDestino(String destino) {
        this.destino = destino;
    }
}