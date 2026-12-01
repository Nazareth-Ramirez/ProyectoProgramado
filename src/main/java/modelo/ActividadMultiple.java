/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kaysc
 */
public class ActividadMultiple extends PaginaActividad {

    private String[] opciones;
    private String respuestaCorrecta;

    public ActividadMultiple(String[] opciones, String respuestaCorrecta, String enunciado, String pista, String titulo, int numeroPagina) {
        super(enunciado, pista, titulo, numeroPagina);
        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public String[] getOpciones() {
        return opciones;
    }

    @Override
    public String getTipo() {
        return "MULTIPLE";
    }

    @Override
    public boolean validarRespuesta(String respuesta) {
        return respuestaCorrecta.equals(respuesta);
    }

}
