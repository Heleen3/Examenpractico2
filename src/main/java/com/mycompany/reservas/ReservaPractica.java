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
public class ReservaPractica extends Reservas{
    private String materia;

    public ReservaPractica(String materia, Aula aula, String responsable, LocalDateTime fechaReserva, String estado) {
        super(aula, responsable, fechaReserva, estado);
        this.materia = materia;
    }

    
    
    @Override
        public boolean mostrarDetalles(){
        System.out.println("Materia: "+ materia + "\nAula: " + getAula().mostrarAula() 
        + "\nResponsable: " + getResponsable()+
        "\nFecha: " + getFechaReserva() + 
        "\nEstado: " + getEstado());
        return true;
    }
}
