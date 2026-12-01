/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kaysc
 */
public class ActividadArrastrar extends PaginaActividad {
    
    private String elemento;
    private String respuestaCorrecta;

    public ActividadArrastrar(String elemento, String respuestaCorrecta, String enunciado, String pista, String titulo, int numeroPagina) {
        super(enunciado, pista, titulo, numeroPagina);
        this.elemento = elemento;
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public String getElemento() {
        return elemento;
    }

    public String getRespuestaCorrecta() {
        return respuestaCorrecta;
    }


    @Override
    public String getTipo() {
        return "ARRASTRAR";
    }

    @Override
    public boolean validarRespuesta(String respuesta) {
        if (respuesta == null) {
            return false;
        }

        String[] datos = respuesta.split(":", -1);

        if (datos.length != 2) {
            return false;
        }

        String elementoSeleccionado = datos[0].trim();
        String destinoSeleccionado = datos[1].trim();

        return elemento.equalsIgnoreCase(elementoSeleccionado) && respuestaCorrecta.equalsIgnoreCase(destinoSeleccionado);
    }
    
}
