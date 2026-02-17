/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6u1misionesespaciales;

/**
 *
 * @author Leonardo
 */
public class MisionColonizacion extends MisionesEspaciales implements Autoreparable {

    private int numColonos;

    public MisionColonizacion(String nombre, double duracionDias, double distanciaKm, String destino, int numColonos) {
        super(nombre, duracionDias, distanciaKm, destino);
        this.numColonos = numColonos;
    }

    @Override
    public double calcularCostoOperacion() {
        double costo = (duracionDias * 500000) + (distanciaKm * 100000);
        return (numColonos * 100000) + costo;
    }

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

    @Override
    public String ejecutarAutoreparacion() {
        return "Efectua Autoreparacion";
    }

}
