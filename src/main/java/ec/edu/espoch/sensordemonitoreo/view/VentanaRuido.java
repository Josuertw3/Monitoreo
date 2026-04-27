/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.sensordemonitoreo.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author AKRU
 */
public class VentanaRuido extends JFrame  {
  
    private JTextField txtDecibeles;
    private JLabel lblResultado;
    private JButton btnCalcular;

    public VentanaRuido() {
        setTitle("Sistema de Monitoreo de Ruido Ambiental");
        setSize(420, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTexto = new JLabel("Ingrese el nivel de ruido (dB):");
        lblTexto.setBounds(40, 40, 200, 25);
        add(lblTexto);

        txtDecibeles = new JTextField();
        txtDecibeles.setBounds(240, 40, 100, 25);
        add(txtDecibeles);

        btnCalcular = new JButton("Evaluar Ruido");
        btnCalcular.setBounds(130, 90, 150, 35);
        add(btnCalcular);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(40, 150, 330, 25);
        add(lblResultado);

        btnCalcular.addActionListener(e -> evaluarRuido());
    }

    private void evaluarRuido() {
        double decibeles = Double.parseDouble(txtDecibeles.getText());

        if (decibeles < 50) {
            lblResultado.setText("Resultado: Ruido bajo");
        } else if (decibeles <= 70) {
            lblResultado.setText("Resultado: Ruido moderado");
        } else {
            lblResultado.setText("Resultado: Ruido alto");
        }
    }
}


