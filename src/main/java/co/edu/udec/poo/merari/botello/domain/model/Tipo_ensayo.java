package co.edu.udec.poo.merari.botello.domain.model;

public class Tipo_ensayo {

    private int id_tipo_ensayo;
    private String nombre;
    private String norma_referencia;
    private String condiciones_minimas;

    public Tipo_ensayo() {
    }

    public Tipo_ensayo(int id_tipo_ensayo, String nombre, String norma_referencia, String condiciones_minimas)
    {
        this.id_tipo_ensayo = id_tipo_ensayo;
        this.nombre = nombre;
        this.norma_referencia = norma_referencia;
        this.condiciones_minimas = condiciones_minimas;
    }

    public int getId_tipo_ensayo() {
        return id_tipo_ensayo;
    }

    public void setId_tipo_ensayo(int id_tipo_ensayo) {
        this.id_tipo_ensayo = id_tipo_ensayo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNorma_referencia() {
        return norma_referencia;
    }

    public void setNorma_referencia(String norma_referencia) {
        this.norma_referencia = norma_referencia;
    }

    public String getCondiciones_minimas() {
        return condiciones_minimas;
    }

    public void setCondiciones_minimas(String condiciones_minimas) {
        this.condiciones_minimas = condiciones_minimas;
    }

    @Override
    public String toString() {
        return "Tipo de ensayo{" +
                "id tipo de ensayo=" + id_tipo_ensayo +
                ", nombre='" + nombre + '\'' +
                ", norma de referencia='" + norma_referencia + '\'' +
                ", condiciones minimas='" + condiciones_minimas;
    }
}