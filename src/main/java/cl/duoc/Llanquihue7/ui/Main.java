package cl.duoc.Llanquihue7.ui;


import cl.duoc.Llanquihue7.data.GestorServicios;
import cl.duoc.Llanquihue7.model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        GestorServicios gestor  = new GestorServicios();

        System.out.println ("==== Servicios de Llanquihue7====");
        for (ServicioTuristico servicios: gestor.getServicios()) {
            servicios.mostrarInformacion();
        }
    }
}
