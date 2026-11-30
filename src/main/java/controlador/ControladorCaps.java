/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Libro;
import modelo.Progreso;
import vista.GUI_Historia;
import vista.GUI_Menu;

/**
 *
 * @author Usuario
 */
public class ControladorCaps implements ActionListener {

    //Vistas
    private GUI_Menu vistaMenu;
    private Progreso progreso = new Progreso();

    private GUI_Historia vistaCap1;
    private ControladorActividades actividades;
    

    private int paginaActual = 0;
    private int inicioCap1 = 0;
    private int finCap1 = 6;
    
    
    //Modelo
    private Libro modelo;

    public ControladorCaps(GUI_Menu vistaMenu,  Libro modelo) {
        this.vistaMenu = vistaMenu;
        this.vistaCap1 = new GUI_Historia();
        this.actividades = actividades;
        this.modelo = modelo;
        
        vistaCap1.addHistoria(this);
    }
    
    
    

    
    
    

    @Override
    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        switch (op) {

            //COMANDOS CAP1
            case "SIGUIENTE":
                siguienteCap1();
                break;
            case "ANTERIOR":
                anteriorCap1();
                break;
            case "VOLVER":
                volverMenu();
                break;
            case "PREGUNTAS":
                actividades.preguntasCap1();
                break;

            //COMANDOS CAP2
            //COMANDOS CAP3
        }
    }

    private void volverMenu() {
        if (vistaCap1 != null) {
            vistaCap1.dispose();

//            vistaActividad.dispose();
//            resultados.dispose();
        }
        if (vistaMenu != null) {
            vistaMenu.setLocationRelativeTo(null);
            vistaMenu.setVisible(true);
        }
    }

      //CAPITULO UNO
    
    public void abrirCap1() {
        if (vistaMenu != null) {
            vistaMenu.dispose();
        }
        mostrarPagina();
        vistaCap1.setLocationRelativeTo(null);
        vistaCap1.setVisible(true);
    }

    public void mostrarPagina() {
        vistaCap1.mostraInfo(
                modelo.obtenerCap(paginaActual).mostrarContenido()
        );
    }
    
    public void siguienteCap1() {

        if (paginaActual < finCap1) {
            paginaActual++;
            mostrarPagina();
        }
        if (paginaActual == finCap1){
            vistaCap1.habilitarBotones(false, true, false);
        }
    }
    public void anteriorCap1() {

        if (paginaActual > inicioCap1) {
            paginaActual--;
            mostrarPagina();
        }

    }
}
