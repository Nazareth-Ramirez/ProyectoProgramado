/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author kaysc
 */
public class Progreso {
    
    private ArrayList<Boolean> historial = new ArrayList<>();

    public Progreso() {
    }

    public void registrarRespuesta(boolean correcta) {
        historial.add(correcta);
    }

    public int obtenerAciertos() {
        int aciertos = 0;

        for (boolean respuesta : historial) {
            if (respuesta) {
                aciertos++;
            }
        }

        return aciertos;
    }

    public int obtenerErrores() {
        return historial.size() - obtenerAciertos();
    }
    
    public int obtenerRespondidas() {
        return historial.size();
    }
}
