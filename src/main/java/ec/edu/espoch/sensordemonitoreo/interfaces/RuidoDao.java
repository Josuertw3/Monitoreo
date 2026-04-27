/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ec.edu.espoch.sensordemonitoreo.interfaces;

import ec.edu.espoch.sensordemonitoreo.data.MedicionRuido;
import java.util.List;

public interface RuidoDao {

    void guardar(MedicionRuido medicion);

    List<MedicionRuido> listar();
}
