/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6u1misionesespaciales;

/**
 *
 * @author Leonardo
 */
public class MisionInvestigacion extends MisionesEspaciales implements Comunicable, Autoreparable {

    private int numExperimentos;
    private int numCientificos;

    public MisionInvestigacion(String nombre, double duracionDias, double distanciaKm, String destino, int numExperimentos, int numCientificos) {
        super(nombre, duracionDias, distanciaKm, destino);
        this.numExperimentos = numExperimentos;
        this.numCientificos = numCientificos;
    }

    @Override
    public double calcularCostoOperacion() {
        double costo = (duracionDias * 500000) + (distanciaKm * 100000);
        return (numExperimentos * 100000) + (numCientificos * 10000) + costo;
    }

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

    @Override
    public String transmitirDatos() {
        return "Transmite Datos";
    }

    @Override
    public String ejecutarAutoreparacion() {
        return "Efectua Autoreparacion";
    }

}
