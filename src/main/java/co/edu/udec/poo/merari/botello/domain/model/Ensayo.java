package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Ensayo {

        private int id_ensayo;
        private String nombre;
        private String observaciones;
        private LocalDate fecha_realizacion;
        private String resultado;

        private Control_calidad control_calidad;
        private Muestra muestra;
        private Tipo_ensayo tipo_ensayo;
        private List<Medida> medidas;

        public Ensayo() {
            this.medidas = new ArrayList<>();
        }

        public Ensayo(int id_ensayo, String nombre, LocalDate fecha_realizacion, String resultado, String observaciones)
        {
            this.id_ensayo = id_ensayo;
            this.nombre = nombre;
            this.fecha_realizacion = fecha_realizacion;
            this.resultado = resultado;
            this.observaciones = observaciones;
            this.medidas = new ArrayList<>();
        }

        public int getId_ensayo() {
            return id_ensayo;
        }

        public void setId_ensayo(int id_ensayo) {
            this.id_ensayo = id_ensayo;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public LocalDate getFecha_realizacion() {
            return fecha_realizacion;
        }

        public void setFecha_realizacion(LocalDate fecha_realizacion) {
            this.fecha_realizacion = fecha_realizacion;
        }

        public String getResultado() {
            return resultado;
        }

        public void setResultado(String resultado) {
            this.resultado = resultado;
        }

        public String getObservaciones() {
            return observaciones;
        }

        public void setObservaciones(String observaciones) {
            this.observaciones = observaciones;
        }

        public Control_calidad getControl_calidad() {
            return control_calidad;
        }

        public void setControl_calidad(Control_calidad control_calidad) {
            this.control_calidad = control_calidad;
        }
        public Muestra getMuestra() {
            return muestra;
        }

        public void setMuestra(Muestra muestra) {
            this.muestra = muestra;
        }

        public void asociarMuestra(Muestra muestra) {
            if (muestra == null) {
                return;
            }

            if (this.muestra != null && this.muestra != muestra) {
                this.muestra.getEnsayos().remove(this);
            }

            this.muestra = muestra;

            if (!muestra.getEnsayos().contains(this)) {
                muestra.getEnsayos().add(this);
            }
        }

        public Tipo_ensayo getTipo_ensayo() {
            return tipo_ensayo;
        }

        public void setTipo_ensayo(Tipo_ensayo tipo_ensayo) {
            this.tipo_ensayo = tipo_ensayo;
        }

        public List<Medida> getMedidas() {
            return medidas;
        }

        public void setMedidas(List<Medida> medidas) {
            this.medidas = medidas;
        }

        public void agregarMedida(Medida medida) {
            if (medida != null && !medidas.contains(medida)) {
                medidas.add(medida);
                medida.setEnsayo(this);
            }
        }

        @Override
        public String toString() {
            return "Ensayo " +
                    "id de ensayo: " + id_ensayo +
                    ", nombre: '" + nombre + '\'' +
                    ", fecha de realizacion: " + fecha_realizacion +
                    ", resultado: '" + resultado + '\'' +
                    ", observaciones: '" + observaciones
                    ;
        }
}
