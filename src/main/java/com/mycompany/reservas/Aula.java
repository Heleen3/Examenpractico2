/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.reservas;

/**
 *
 * @author MINEDUCYT
 */
public class Aula {
    private String nombreAula;
    private String tipoAula;
    private int capacidad;

    public Aula(String nombreAula, String tipoAula, int capacidad) {
        this.nombreAula = nombreAula;
        this.tipoAula = tipoAula;
        this.capacidad = capacidad;
    }
    

    public String getNombreAula() {
        return nombreAula;
    }

    public void setNombreAula(String nombreAula) {
        this.nombreAula = nombreAula;
    }

    public String getTipoAula() {
        return tipoAula;
    }

    public void setTipoAula(String tipoAula) {
        this.tipoAula = tipoAula;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    public String mostrarAula(){
        return "\nNombre: " + nombreAula + ", tipo de aula: " + tipoAula + ", capacidad de estudiantes: " + capacidad;
    }
}
