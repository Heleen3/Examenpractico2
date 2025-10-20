/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.reservas;

/**
 *
 * @author MINEDUCYT
 */
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;

public class ReservaApp {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Aula> aulas = new ArrayList<>();
        ArrayList<Reservas> reservas = new ArrayList<>();

        int opcion;

        do {
            System.out.println("---------SISTEMA DE RESERVAS------------");
            System.out.println("1. Registrar aula");
            System.out.println("2. Listar aulas");
            System.out.println("3. Registrar reserva");
            System.out.println("4. Listar reservas");
            System.out.println("5. Modificar responsables");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine(); // limpiar buffer

            switch (opcion) {

                //REGISTRAR AULA
                case 1:
                    System.out.print("Nombre del aula: ");
                    String nombre = entrada.nextLine();

                    System.out.println("Tipo de aula:");
                    System.out.println("1. TEORICA");
                    System.out.println("2. LABORATORIO");
                    System.out.println("3. AUDITORIO");
                    System.out.print("Seleccione una opción: ");
                    int tipo = entrada.nextInt();
                    entrada.nextLine();

                    String tipoAula;
                    if (tipo == 1) {
                        tipoAula = "TEORICA";
                    } else if (tipo == 2) {
                        tipoAula = "LABORATORIO";
                    } else if (tipo == 3) {
                        tipoAula = "AUDITORIO";
                    } else {
                        tipoAula = "TEORICA"; // opción por defecto
                        System.out.println("Opción inválida, se asignará TEORICA por defecto.");
                    }

                    System.out.print("Capacidad del aula: ");
                    int capacidad = entrada.nextInt();
                    entrada.nextLine();

                    Aula aula = new Aula(nombre, tipoAula, capacidad);

                    aulas.add(aula);
                    System.out.println("Se registro el aula exitosamente: " + aula.mostrarAula());

                    break;

                case 2: // Listar aulas
                    if (aulas.isEmpty()) {
                        System.out.println("No hay aulas registradas.");
                    } else {
                        for (Aula a : aulas) {
                            System.out.println(a.mostrarAula());
                        }
                    }
                    break;

                case 3: // Registrar reserva
                    if (aulas.isEmpty()) {
                        System.out.println("Debe registrar un aula primero.");
                        break;
                    }

                    // Mostrar aulas disponibles con números
                    System.out.println("Aulas disponibles:");
                    for (int i = 0; i < aulas.size(); i++) {
                        System.out.println((i + 1) + ". " + aulas.get(i).getNombreAula());
                    }

                    System.out.print("Seleccione el aula por número: ");
                    int numAula = entrada.nextInt();
                    entrada.nextLine();

                    Aula aulaSeleccionada = null;
                    if (numAula >= 1 && numAula <= aulas.size()) {
                        aulaSeleccionada = aulas.get(numAula - 1);
                    } else {
                        System.out.println("Número de aula inválido.");
                        break;
                    }

                    // Selección de tipo de reserva
                    System.out.println("Tipo de reserva:");
                    System.out.println("1. Clase");
                    System.out.println("2. Evento");
                    System.out.println("3. Práctica");
                    System.out.print("Seleccione una opción: ");
                    int tipoReserva = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Responsable de la reserva: ");
                    String responsable = entrada.nextLine();

                    // Fecha automática
                    LocalDateTime fechaReserva = LocalDateTime.now();

                    Reservas nuevaReserva;

                    switch (tipoReserva) {
                        case 1:
                            System.out.print("Nombre de la clase: ");
                            String clase = entrada.nextLine();
                            nuevaReserva = new ReservaClase(clase, aulaSeleccionada, responsable, fechaReserva,  "Activa");
                            break;
                        case 2:
                            System.out.print("Tipo de evento : CONFERENCIA, TALLER, REUNION");
                            String tipoEvento = entrada.nextLine();
                            nuevaReserva = new ReservaEvento(tipoEvento, aulaSeleccionada, responsable, fechaReserva, "Activa");
                            break;
                        case 3:
                            System.out.print("Nombre de la práctica: ");
                            String practica = entrada.nextLine();
                            nuevaReserva = new ReservaPractica(practica, aulaSeleccionada, responsable, fechaReserva, "Activa");
                            break;
                        default:
                            System.out.println("Opción inválida.");
                            nuevaReserva = null;
                    }

                    if (nuevaReserva != null) {
                        reservas.add(nuevaReserva);
                        System.out.println("Reserva registrada correctamente. Fecha: " + fechaReserva);
                    }
                    break;

                case 4: // Listar reservas
                    if (reservas.isEmpty()) {
                        System.out.println("No hay reservas registradas.");
                    } else {
                        for (Reservas r : reservas) {
                            r.mostrarDetalles();
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 5: // Modificar responsables
                    if (reservas.isEmpty()) {
                        System.out.println("No hay reservas registradas.");
                        break;
                    }
                    for (Reservas r : reservas) {
                        System.out.println("Responsable actual: " + r.getResponsable());
                        System.out.print("Nuevo responsable (dejar vacío si no desea cambiar): ");
                        String nuevoResp = entrada.nextLine();
                        if (!nuevoResp.isEmpty()) {
                            r.setResponsable(nuevoResp);
                            System.out.println("Responsable actualizado.");
                        }
                    }
                    break;

                case 6:
                    System.out.println(" Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 6);

        entrada.close();
    }
}
