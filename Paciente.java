/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrosturnosclinica;

public class Paciente {
    private String nombre;
    private int urgencia;

    public Paciente(String nombre, int urgencia) {
        this.nombre = nombre;
        this.urgencia = urgencia;
    }

    public int getUrgencia() {
        return urgencia;
    }

    @Override
    public String toString() {
        return nombre + " (urgencia " + urgencia + ")";
    }
}
