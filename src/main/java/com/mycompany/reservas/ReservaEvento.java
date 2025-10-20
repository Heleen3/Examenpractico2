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
public class ReservaEvento extends Reservas{
    private String tipoEvento;

    public ReservaEvento(String tipoEvento, Aula aula, String responsable, LocalDateTime fechaReserva, String estado) {
        super(aula, responsable, fechaReserva, estado);
        this.tipoEvento = tipoEvento;
    }

    
    
    @Override
        public boolean mostrarDetalles(){
        System.out.println("Tipo de evento: "+ tipoEvento + "\nAula: " + getAula().mostrarAula()
        + "\nResponsable: " + getResponsable()
        +
        "\nFecha: " + getFechaReserva() + 
        "\nEstado: " + getEstado());
        return true;
    }
}
