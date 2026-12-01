/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kaysc
 */
public class ActividadVerdaderoFalso extends PaginaActividad {

    private boolean respuestaCorrecta;

    public ActividadVerdaderoFalso(boolean respuestaCorrecta, String enunciado, String pista, String titulo, int numeroPagina) {
        super(enunciado, pista, titulo, numeroPagina);
        this.respuestaCorrecta = respuestaCorrecta;
    }

    @Override
    public String getTipo() {
        return "VERDADERO_FALSO";
    }

    @Override
    public boolean validarRespuesta(String respuesta) {
        if (respuesta == null) {
            return false;
        }

        if (respuesta.equalsIgnoreCase("Verdadero")) {
            return respuestaCorrecta == true;
        }

        if (respuesta.equalsIgnoreCase("Falso")) {
            return respuestaCorrecta == false;
        }

        return false;
    } 

}