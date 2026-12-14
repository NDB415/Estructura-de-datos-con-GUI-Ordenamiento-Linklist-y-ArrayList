/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructura_de_datos_proyecto1;

/**
 *
 * @author nelso
 */
public class Evento {

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public String getHoras() {
        return horas;
    }

    public void setHoras(String horas) {
        this.horas = horas;
    }

    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    public String getNombrecompeticion() {
        return nombrecompeticion;
    }

    public void setNombrecompeticion(String nombrecompeticion) {
        this.nombrecompeticion = nombrecompeticion;
    }

    public String getPaiscompeticion() {
        return paiscompeticion;
    }

    public void setPaiscompeticion(String paiscompeticion) {
        this.paiscompeticion = paiscompeticion;
    }

    public String getEquipoa() {
        return equipoa;
    }

    public void setEquipoa(String equipoa) {
        this.equipoa = equipoa;
    }

    public String getEquipob() {
        return equipob;
    }

    public void setEquipob(String equipob) {
        this.equipob = equipob;
    }

    public Evento() {
    }

    public Evento(int id, int anio, int mes, int dia, String horas, String deporte, String nombrecompeticion, String paiscompeticion, String equipoa, String equipob) {
        this.id = id;
        this.anio = anio;
        this.mes = mes;
        this.dia = dia;
        this.horas = horas;
        this.deporte = deporte;
        this.nombrecompeticion = nombrecompeticion;
        this.paiscompeticion = paiscompeticion;
        this.equipoa = equipoa;
        this.equipob = equipob;
    }

    @Override
    public String toString() {
        return "Evento [id=" + id + ", año=" + anio + ", mes=" + mes + ", dia=" + dia + ", horas=" + horas + ", deporte=" + deporte
                + ", nombre de la competición=" + nombrecompeticion + ", país de la competición=" + paiscompeticion + ", equipoa=" + equipoa
                + ", equipob=" + equipob + "]";
    }
    
    private int id;
    private int anio;
    private int mes;
    private int dia;
    private String horas;
    private String deporte;
    private String nombrecompeticion;
    private String paiscompeticion;
    private String equipoa;
    private String equipob;
}
