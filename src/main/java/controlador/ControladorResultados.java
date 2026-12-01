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
import vista.GUI_ActividadPreguntaMulti;
import vista.GUI_Final;
import vista.GUI_Menu;

/**
 *
 * @author Usuario
 */
public class ControladorResultados implements ActionListener {

    private GUI_Menu vistaMenu;
    private GUI_Final vistaResultados;
    private Libro modelo;
    private Progreso progreso;

    public ControladorResultados(GUI_Menu vistaMenu, Libro modelo, Progreso progreso) {
        this.vistaMenu = vistaMenu;
        this.modelo = modelo;
        this.progreso = progreso;

        vistaResultados = new GUI_Final();
        vistaResultados.addFinalListener(this);
    }

    

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        switch (op){
            case "VOLVERMENU":
                volverMenu();
                break;
            case "SALIR":
                System.exit(0);
                break;
        }

    }
    
    public void volverMenu() {
        vistaResultados.dispose();
        vistaMenu.setLocationRelativeTo(null);
        vistaMenu.setVisible(true);
    }
    
    
    public void abrirResultados() {
        int respondidas = progreso.obtenerRespondidas();
        int aciertos = progreso.obtenerAciertos();
        int errores = progreso.obtenerErrores();

        String texto = "Preguntas respondidas: " + respondidas
                + "\nRespuestas correctas: " + aciertos
                + "\nRespuestas incorrectas: " + errores;

        modelo.guardarResultado(texto);

        vistaResultados.setLocationRelativeTo(null);
        vistaResultados.setVisible(true);
        JOptionPane.showMessageDialog(vistaResultados, texto);
    }

}
