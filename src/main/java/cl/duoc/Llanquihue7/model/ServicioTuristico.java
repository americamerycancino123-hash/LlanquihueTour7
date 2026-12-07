package cl.duoc.Llanquihue7.model;

public class ServicioTuristico {


        private String nombre;
        private int duracionHoras;

        public ServicioTuristico(String nombre, int duracionHoras) {
            this.nombre = nombre;
            this.duracionHoras = duracionHoras;
        }

        public String getNombre() {
            return nombre;
        }
        public int getDuracionHoras() {
            return duracionHoras;
        }
        public void setNombre(String nombre) {
            this.nombre = nombre;
        }
        public void mostrarInformacion() {
            System.out.println("Nombre: " + nombre +" - Duracion horas: " + duracionHoras + "hrs");

        }

        @Override
        public String toString() {
            return "ServicioTuristico {"+
                    "nombre='"+ nombre +'\'' +
                    ", duracionHoras=" + duracionHoras+
                    '}';

        }


            }


