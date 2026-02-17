/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6u1misionesespaciales;

/**
 *
 * @author Leonardo
 */
public abstract class MisionesEspaciales {

    private String nombre;
    double duracionDias;
    double distanciaKm;
    private String destino;

    public MisionesEspaciales(String nombre, double duracionDias, double distanciaKm, String destino) {
        this.nombre = nombre;
        this.duracionDias = duracionDias;
        this.distanciaKm = distanciaKm;
        this.destino = destino;
    }

    public abstract double calcularCostoOperacion();
    
    public abstract void mostrarDetalles();
    
    public void iniciarMision() {
        System.out.println("La mision: " + getNombre() + " con destino a " + getDestino() + " ha sido iniciada.");
    }
    
    public void finalizarMision() {
        System.out.println("La mision: " + getNombre() + " ha sido finalizada.");
    }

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
