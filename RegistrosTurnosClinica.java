/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrosturnosclinica;

import java.util.Scanner;

public class RegistrosTurnosClinica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorTurnos gestor = new GestorTurnos();
        int opcion;

        do {
            System.out.println("\n1. Agregar paciente");
            System.out.println("2. Mostrar pacientes");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Urgencia (1 a 5): ");
                    int urgencia = sc.nextInt();
                    sc.nextLine();
                    gestor.agregarPaciente(nombre, urgencia);
                }
                case 2 -> gestor.mostrarPacientes();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }
}
