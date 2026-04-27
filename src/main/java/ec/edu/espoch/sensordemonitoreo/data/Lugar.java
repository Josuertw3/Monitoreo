/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.sensordemonitoreo.data;

/**
 *
 * @author AKRU
 */
public class Lugar {
      private String nombre;
    private String ubicacion;

    public Lugar(String nombre, String ubicacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public void mostrarLugar() {
        System.out.println("Lugar: " + nombre);
        System.out.println("Ubicación: " + ubicacion);
    }
}
