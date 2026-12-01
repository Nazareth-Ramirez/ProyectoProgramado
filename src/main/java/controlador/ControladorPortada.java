/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Libro;
import vista.GUI_ActividadPreguntaMulti;
import vista.GUI_Historia;
import vista.GUI_Inicio;
import vista.GUI_Menu;


/**
 *
 * @author Usuario
 */
public class ControladorPortada implements ActionListener{
    
    private GUI_Inicio vista = new GUI_Inicio();

    public ControladorPortada() {
        vista.addInicio(this);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        
        String op = e.getActionCommand();
        switch (op){
            case "INICIAR":
                abrirMenu();
                break;
            case "SALIR":
//                vista.dispose();
                System.exit(0);
                break;
                
        }
        
    }
    
     public void iniciar(){
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
    
    public void abrirMenu() {
        GUI_Menu vistaMenu = new GUI_Menu();
        //ControladorLibro controlMenu = new ControladorLibro(vistaMenu, vista );

        ControladorMenu controlMenu = new ControladorMenu(vistaMenu, vista );

        vista.setVisible(false);
        vistaMenu.setLocationRelativeTo(null);
        vistaMenu.setVisible(true);
    }
    
}
