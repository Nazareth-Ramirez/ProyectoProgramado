/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.Libro;
import modelo.Progreso;
import vista.GUI_Historia;
import vista.GUI_Menu;

/**
 *
 * @author Usuario
 */
public class ControladorCaps implements ActionListener {

    
    private GUI_Menu vistaMenu;
    private GUI_Historia vistaCapitulo;
    private Libro modelo;
    private Progreso progreso;

    private int paginaActual;
    private int inicioCap;
    private int finCap;
    private int numeroCapitulo;

    public ControladorCaps(GUI_Menu vistaMenu, Libro modelo, Progreso progreso, int numeroCapitulo) {
        this.vistaMenu = vistaMenu;
        this.modelo = modelo;
        this.progreso = progreso;
        this.numeroCapitulo = numeroCapitulo;
        vistaCapitulo = new GUI_Historia();

        establecerPaginas();

        paginaActual = inicioCap;
        vistaCapitulo.addHistoria(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        switch (op) {

            //COMANDOS CAP1
            case "SIGUIENTE":
                siguientePagina();
                break;
            case "ANTERIOR":
                anteriorPagina();
                break;
            case "VOLVER":
                volverMenu();
                break;
            case "PREGUNTAS":
                abrirPreguntas();
                break;

            //COMANDOS CAP2
            //COMANDOS CAP3
        }
    }
    
    public void establecerPaginas() {
        if (numeroCapitulo == 0) {
            inicioCap = 0;
            finCap = 6;
        } else if (numeroCapitulo == 1) {
            inicioCap = 7;
            finCap = 9;
        } else {
            inicioCap = 10;
            finCap = 12;
        }
    }

    public void abrirCapitulo() {
        mostrarPagina();
        vistaCapitulo.setLocationRelativeTo(null);
        vistaCapitulo.setVisible(true);
    }

    public void mostrarPagina() {
        String contenido = modelo.obtenerCap(paginaActual).mostrarContenido();
        vistaCapitulo.mostraInfo(contenido);

        boolean hayAnterior = paginaActual > inicioCap;
        boolean haySiguiente = paginaActual < finCap;
        boolean puedeResponder = paginaActual == finCap;

        vistaCapitulo.habilitarBotones(hayAnterior, haySiguiente, puedeResponder);
    }

    public void siguientePagina() {
        if (paginaActual < finCap) {
            paginaActual++;
            mostrarPagina();
        }
    }

    public void anteriorPagina() {
        if (paginaActual > inicioCap) {
            paginaActual--;
            mostrarPagina();
        } else {
            JOptionPane.showMessageDialog(vistaCapitulo, "Estás en la primera página del capítulo.");
        }
    }

    public void abrirPreguntas() {
        vistaCapitulo.dispose();
        ControladorActividades actividades = new ControladorActividades(
                vistaMenu, modelo, progreso, numeroCapitulo);
        actividades.abrirActividad();
        
    }

    public void volverMenu() {
        vistaCapitulo.dispose();
        vistaMenu.setLocationRelativeTo(null);
        vistaMenu.setVisible(true);
    }

   
    
    
}
