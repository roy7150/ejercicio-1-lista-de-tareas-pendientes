/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrosturnosclinica;

import java.util.PriorityQueue;
import java.util.Comparator;

public class GestorTurnos {
    private PriorityQueue<Paciente> cola;

    public GestorTurnos() {
        cola = new PriorityQueue<>(Comparator.comparingInt(Paciente::getUrgencia));
    }

    public void agregarPaciente(String nombre, int urgencia) {
        cola.add(new Paciente(nombre, urgencia));
        System.out.println("Paciente agregado.");
    }

    public void mostrarPacientes() {
        if (cola.isEmpty()) {
            System.out.println("No hay pacientes.");
        } else {
            for (Paciente p : cola) {
                System.out.println("- " + p);
            }
        }
    }
}
