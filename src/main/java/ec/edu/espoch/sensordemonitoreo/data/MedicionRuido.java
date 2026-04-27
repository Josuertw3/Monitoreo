/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.sensordemonitoreo.data;

/**
 *
 * @author AKRU
 */
public class MedicionRuido {
    private double decibeles;
    private String hora;
    private Lugar lugar;

    public MedicionRuido(double decibeles, String hora, Lugar lugar) {
        this.decibeles = decibeles;
        this.hora = hora;
        this.lugar = lugar;
    }

    public double getDecibeles() {
        return decibeles;
    }

    public void mostrarMedicion() {
        lugar.mostrarLugar();
        System.out.println("Hora: " + hora);
        System.out.println("Ruido: " + decibeles + " dB");
    }
}
