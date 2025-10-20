/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.reservas;

/**
 *
 * @author MINEDUCYT
 */
import java.time.LocalDateTime;
public class Reservas {
    private Aula aula;
    private String responsable;
    private LocalDateTime fechaReserva;
    private String estado;

    public Reservas(Aula aula, String responsable, LocalDateTime fechaReserva, String estado) {
        this.aula = aula;
        this.responsable = responsable;
        this.fechaReserva = fechaReserva;
        this.estado = "Activa";
    }

    public Aula getAula() {
        return aula;
    }

    public String getResponsable() {
        return responsable;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }
    
    
    public void cancelarReserva(){
        estado = "Cancelada";
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }
    
    
    public boolean mostrarDetalles(){
        System.out.println("DETALLES DE LA RESERVA: " + "\nAula: " + aula.getNombreAula() + 
        "\nResponsable de la reserva: " + responsable + "\nFecha de la reserva: " +
                fechaReserva + "\nEstado de la reserva: " + estado); 
        return true;
    }
    
}
