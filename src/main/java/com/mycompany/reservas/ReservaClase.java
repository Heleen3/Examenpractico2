/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.reservas;

import java.time.LocalDateTime;

/**
 *
 * @author MINEDUCYT
 */
public class ReservaClase extends Reservas{
    private String clase;

    public ReservaClase(String clase, Aula aula, String responsable, LocalDateTime fechaReserva, String estado) {
        super(aula, responsable, fechaReserva, estado);
        this.clase = clase;
    }
    
    @Override
    public boolean mostrarDetalles(){
        System.out.println("Clase: "+ clase + "\nAula: " + getAula().mostrarAula()
        + "\nResponsable: " + getResponsable()+
        "\nFecha: " + getFechaReserva() + 
        "\nEstado: " + getEstado());
        return true;
    }
    
    
}
