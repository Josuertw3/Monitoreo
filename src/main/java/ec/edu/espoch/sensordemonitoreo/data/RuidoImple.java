/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.sensordemonitoreo.data;

import ec.edu.espoch.sensordemonitoreo.interfaces.RuidoDao;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author AKRU
 */
public class RuidoImple implements RuidoDao {
    private List<MedicionRuido> mediciones;

    public RuidoImple() {
        mediciones = new ArrayList<>();
    }

    @Override
    public void guardar(MedicionRuido medicion) {
        mediciones.add(medicion);
    }

    @Override
    public List<MedicionRuido> listar() {
        return mediciones;
    }
}
