/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kaysc
 */
public class Pagina {
    
    private String titulo;
    private int numeroPagina;

    public Pagina(String titulo, int numeroPagina) {
        this.titulo = titulo;
        this.numeroPagina = numeroPagina;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getNumeroPagina() {
        return numeroPagina;
    }
    
}
