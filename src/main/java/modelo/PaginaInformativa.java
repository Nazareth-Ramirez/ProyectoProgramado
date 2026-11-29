/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kaysc
 */
public class PaginaInformativa extends Pagina{
    
    String contenido;

    public PaginaInformativa(String contenido, String titulo, int numeroPagina) {
        super(titulo, numeroPagina);
        this.contenido = contenido;
    }

    public String getContenido() {
        return contenido;
    }

    public String mostrarContenido() {
        return "Pagina " + getNumeroPagina() + ": " + getTitulo()
                + "\n\n" + getContenido();
    }
 
}
