/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kaysc
 */
public abstract class PaginaActividad extends Pagina implements Evaluable {
    
    private String enunciado;

    public PaginaActividad(String enunciado, String titulo, int numeroPagina) {
        super(titulo, numeroPagina);
        this.enunciado = enunciado;
    }
    
    
    public String getEnunciado() {
        return enunciado;
    }
    
    public abstract String getTipo();
    
    @Override
    public abstract boolean validarRespuesta(String respuesta);
}
