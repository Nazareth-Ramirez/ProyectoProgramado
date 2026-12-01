/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Libro;
import modelo.Progreso;
import vista.GUI_Inicio;
import vista.GUI_Menu;

/**
 *
 * @author Usuario
 */
public class ControladorMenu implements ActionListener {
    
   private GUI_Menu vistaMenu;
    private GUI_Inicio vistaInicio;
    private Libro modelo;
    private Progreso progreso;

    public ControladorMenu(GUI_Menu vistaMenu, GUI_Inicio vistaInicio) {
        this.vistaMenu = vistaMenu;
        this.vistaInicio = vistaInicio;
        modelo = new Libro();
        progreso = new Progreso();

        vistaMenu.addMenuListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();

        switch (op) {
            case "HISTORIA":
               abrirCap();
                break;

            case "ACTIVIDADES":
               abrirActivi();
                break;

            case "RESULTADOS":
               resultados();
                break;

            case "VOLVERPORTADA":
                volverPortada();
                break;
        }
    }

    private void volverPortada() {
        vistaMenu.dispose();
        vistaInicio.setLocationRelativeTo(null);
        vistaInicio.setVisible(true);
    }
    
    public void abrirCap() {
        ControladorCaps historia = new ControladorCaps(vistaMenu, modelo, progreso, 0);
        historia.abrirCapitulo();
        vistaMenu.setVisible(false);
    }
    
    
    public void abrirActivi() {
        ControladorActividades actividades = new ControladorActividades(vistaMenu, modelo, progreso, 0);
        actividades.setRecorridoActividades(true);
        actividades.abrirActividad();
        vistaMenu.setVisible(false);
    }

    
    public void resultados() {
        ControladorResultados resultados = new ControladorResultados(vistaMenu, modelo, progreso);
        resultados.abrirResultados();
        vistaMenu.setVisible(false);
    }
}
