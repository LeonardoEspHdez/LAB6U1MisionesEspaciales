package lab6u1misionesespaciales;

/**
 *
 * @author Leonardo
 */
public class MisionExploracion extends MisionesEspaciales implements Comunicable, Autoreparable {

    private int dificultad;

    public MisionExploracion(String nombre, double duracionDias, double distanciaKm, String destino, int dificultad) {
        super(nombre, duracionDias, distanciaKm, destino);
        this.dificultad = dificultad;
    }

    @Override
    public double calcularCostoOperacion() {
        double costo = (duracionDias * 500000) + (distanciaKm * 100000);
        if (dificultad == 3) {
            return 80000 + costo;
        } else if (dificultad == 2) {
            return 50000 + costo;
        } else {
            return 30000 + costo;
        }
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Costo total de la mision: " + calcularCostoOperacion());
        System.out.println("\nNombre de la mision: " + getNombre());
        System.out.println("Duracion en dias: " + getDuracionDias());
        System.out.println("Distancia en KM: " + getDistanciaKm());
        System.out.println("Destino: " + getDestino());
        System.out.println("Nivel de dificultad: " + dificultad);
        System.out.println("Transmision: " + transmitirDatos());
        System.out.println("Autoreparacion: " + ejecutarAutoreparacion());
    }

    @Override
    public String transmitirDatos() {
        return "Transmite Datos";
    }

    @Override
    public String ejecutarAutoreparacion() {
        return "Efectua Autoreparacion";
    }

}
