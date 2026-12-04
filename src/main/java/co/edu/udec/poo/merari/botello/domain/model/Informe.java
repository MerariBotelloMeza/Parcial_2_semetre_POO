package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Informe {

    private int id_informe;
    private String codigo_informe;
    private LocalDate fecha_emision;
    private String resultados;
    private String conclusiones;
    private String observaciones;
    private String responsable;

    private Control_calidad control_calidad;

    public Informe() {
    }

    public Informe(int id_informe, String codigo_informe, LocalDate fecha_emision, String resultados, String conclusiones, String observaciones, String responsable) {

        this.id_informe = id_informe;
        this.codigo_informe = codigo_informe;
        this.fecha_emision = fecha_emision;
        this.resultados = resultados;
        this.conclusiones = conclusiones;
        this.observaciones = observaciones;
        this.responsable = responsable;
    }

    public int getId_informe() {
        return id_informe;
    }

    public void setId_informe(int id_informe) {
        this.id_informe = id_informe;
    }

    public String getCodigo_informe() {
        return codigo_informe;
    }

    public void setCodigo_informe(String codigo_informe) {
        this.codigo_informe = codigo_informe;
    }

    public LocalDate getFecha_emision() {
        return fecha_emision;
    }

    public void setFecha_emision(LocalDate fecha_emision) {
        this.fecha_emision = fecha_emision;
    }

    public String getResultados() {
        return resultados;
    }

    public void setResultados(String resultados) {
        this.resultados = resultados;
    }

    public String getConclusiones() {
        return conclusiones;
    }

    public void setConclusiones(String conclusiones) {
        this.conclusiones = conclusiones;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public Control_calidad getControl_calidad(){
        return control_calidad;
    }

    public void setControl_calidad(Control_calidad control_calidad){
        this.control_calidad = control_calidad;
    }


    @Override
    public String toString() {
        return "Informe " +
                "id de informe: " + id_informe +
                ", codigo de informe: '" + codigo_informe + '\'' +
                ", fecha de emision: " + fecha_emision +
                ", resultados: '" + resultados + '\'' +
                ", conclusiones: '" + conclusiones + '\'' +
                ", observaciones: '" + observaciones + '\'' +
                ", responsable: '" + responsable ;
    }
}