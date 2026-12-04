package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Control_calidad {

        private int id_control;
        private LocalDate fecha_control;
        private String resultado;
        private String observaciones;
        private String estado;

        private Lote lote;
        private Laboratorio laboratorio;
        private Informe informe;
        private Certificado_calidad certificado;
        private List<Ensayo> ensayos;


        public Control_calidad() {
            this.ensayos = new ArrayList<>();
        }

        public Control_calidad(int id_control, LocalDate fecha_control, String resultado, String observaciones, String estado) {

            this.id_control = id_control;
            this.fecha_control = fecha_control;
            this.resultado = resultado;
            this.observaciones = observaciones;
            this.estado = estado;
            this.ensayos = new ArrayList<>();
        }

        public int getId_control() {
            return id_control;
        }

        public void setId_control(int id_control) {
            this.id_control = id_control;
        }

        public LocalDate getFecha_control() {
            return fecha_control;
        }

        public void setFecha_control(LocalDate fecha_control) {
            this.fecha_control = fecha_control;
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

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }

        public Lote getLote() {
            return lote;
        }

        public void setLote(Lote lote) {
            this.lote = lote;
        }

        public Laboratorio getLaboratorio() {
            return laboratorio;
        }

        public void setLaboratorio(Laboratorio laboratorio){
            this.laboratorio = laboratorio;
        }

        public Informe getInforme() {
            return informe;
        }

        public void setInforme(Informe informe) {
            this.informe = informe;
        }

        public void asociarInforme(Informe informe) {
            if (informe == null) {
                return;
            }

            if (informe.getControl_calidad() != null &&
                    informe.getControl_calidad() != this) {
                return;
            }

            if (this.informe != null) {
                this.informe.setControl_calidad(null);
            }

            this.informe = informe;
            informe.setControl_calidad(this);
        }

        public Certificado_calidad getCertificado(){
            return certificado;
        }

        public void setCertificado(Certificado_calidad certificado){
            this.certificado = certificado;
        }

        public void asociarCertificado(Certificado_calidad certificado) {
            if (certificado == null) {
                return;
            }

            if (certificado.getControl_calidad() != null &&
                    certificado.getControl_calidad() != this) {
                return;
            }

            if (this.certificado != null) {
                this.certificado.setControl_calidad(null);
            }

            this.certificado = certificado;
            certificado.setControl_calidad(this);
        }

        public List<Ensayo> getEnsayos() {
            return ensayos;
        }

        public void setEnsayos(List<Ensayo> ensayos) {
            this.ensayos = ensayos;
        }

        public void agregarEnsayo(Ensayo ensayo) {
            if (ensayo != null && !ensayos.contains(ensayo)) {
                ensayos.add(ensayo);
                ensayo.setControl_calidad(this);
            }
        }

    @Override
        public String toString() {
            return "Control de calidad " +
                    "id de control: " + id_control +
                    ", fecha de control: " + fecha_control +
                    ", resultado: '" + resultado + '\'' +
                    ", observaciones: '" + observaciones + '\'' +
                    ", estado: '" + estado;
        }
}
