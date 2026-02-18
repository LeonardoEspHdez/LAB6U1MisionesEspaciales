package lab6u1misionesespaciales;

import java.util.ArrayList;

/**
 * Clase principal del sistema de gestión de misiones espaciales. Aquí se prueba
 * el uso de herencia, polimorfismo y enlace dinámico.
 *
 * @author Leonardo
 */
public class LAB6U1MisionesEspaciales {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Crea una colección ArrayList<MisionEspacial>
        ArrayList<MisionesEspaciales> misiones = new ArrayList<>();

        // Agrega diferentes tipos de misiones
        // Usamos los datos de prueba del documento para TerraNova
        misiones.add(new MisionExploracion("TerraNova", 120, 1500, "Pandora", 3));
        misiones.add(new MisionColonizacion("Ares I", 365, 54000000, "Marte", 50));
        misiones.add(new MisionInvestigacion("Europa", 200, 62800000, "Europa", 15, 5));

        // Recorre la colección y llamar métodos usando enlace dinámico
        for (MisionesEspaciales mision : misiones) {
            mision.iniciarMision();
            mision.mostrarDetalles();
            System.out.println();
            mision.finalizarMision();
            System.out.println("--------------------------------------------------");
        }
    }
}