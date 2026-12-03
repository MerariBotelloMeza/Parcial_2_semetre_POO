package co.edu.udec.poo.merari.botello.domain.model;

public class Laboratorio {

        private int id_laboratorio;
        private String nombre;
        private String ubicacion;
        private String responsable;
        private String estado;

        public Laboratorio() {
        }

        public Laboratorio(int id_laboratorio, String nombre, String ubicacion, String responsable, String estado) {

            this.id_laboratorio = id_laboratorio;
            this.nombre = nombre;
            this.ubicacion = ubicacion;
            this.responsable = responsable;
            this.estado = estado;
        }

        public int getId_laboratorio() {
            return id_laboratorio;
        }

        public void setId_laboratorio(int id_laboratorio) {
            this.id_laboratorio = id_laboratorio;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getUbicacion() {
            return ubicacion;
        }

        public void setUbicacion(String ubicacion) {
            this.ubicacion = ubicacion;
        }

        public String getResponsable() {
            return responsable;
        }

        public void setResponsable(String responsable) {
            this.responsable = responsable;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }

        @Override
        public String toString() {
            return " Laboratorio " +
                    "id de laboratorio: " + id_laboratorio +
                    ", nombre: '" + nombre + '\'' +
                    ", ubicacion: '" + ubicacion + '\'' +
                    ", responsable: " + responsable + '\'' +
                    ", estado: '" + estado;
        }
}
