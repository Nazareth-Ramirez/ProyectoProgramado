/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Libro;
import vista.GUI_Inicio;
import vista.GUI_Menu;

/**
 *
 * @author Usuario
 */
public class ControladorLibro implements ActionListener {
    
   // Vistas principales
    private GUI_Menu vistaMenu;
    private GUI_Inicio vistaInicio;

    // Modelo
    private Libro modelo;

    // Otros controladores
    private ControladorCaps controladorCaps;
    private ControladorActividades controladorActivi;

    public ControladorLibro(GUI_Menu vistaMenu, GUI_Inicio vistaInicio) {

        modelo = new Libro();
        controladorCaps = new ControladorCaps( vistaMenu ,modelo);
        this.vistaMenu = vistaMenu;
        this.vistaInicio = vistaInicio;

//        controladorCaps = new ControladorCaps();
//        controladorActivi = new ControladorActivi(|);

        vistaMenu.addMenuListener(this);
    }
    
    
    

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        
        switch(op){
            
            //BOTONES MENU
            case "HISTORIA":
                controladorCaps.abrirCap1();
                break;
            case "ACTIVIDADES":
                controladorActivi.preguntasCap1();
                break;
            case "RESULTADOS":
                
                break;
            case "VOLVERPORTADA":
                volverPortada();
                break;
                
           
        }
        
    }
    
    
    
    private void volverPortada() {
        if (vistaMenu != null) {
            vistaMenu.dispose();
            
        }
        if (vistaInicio != null) {
            vistaInicio.setLocationRelativeTo(null);
            vistaInicio.setVisible(true);
        }
        
    }
    
    
}
