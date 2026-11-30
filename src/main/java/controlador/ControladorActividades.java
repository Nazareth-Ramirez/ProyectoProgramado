/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.ActividadMultiple;
import modelo.Libro;
import vista.GUI_Capitulo1Preguntas;
import vista.GUI_Historia;
import vista.GUI_Inicio;
import vista.GUI_Menu;

/**
 *
 * @author Usuario
 */
public class ControladorActividades implements ActionListener{
    
    //Vistas
    private GUI_Menu vistaMenu;
    private GUI_Historia vistaCap1;
    private GUI_Capitulo1Preguntas vistaAct1;
    private GUI_Inicio vista;

    private int indicePregunta = 0;
    private int inicioPregunta = 0;
    private int finPregunta = 4;
    
    
    
    private boolean preguntaRespondida = false;
    
    //Modelo
    private Libro modelo;

    public ControladorActividades() {
        this.vistaMenu = vistaMenu;
        this.vistaCap1 = vistaCap1;
        this.vistaAct1 = vistaAct1;
        this.vista = vista;
        this.modelo = modelo;
        
        vistaCap1.addHistoria(this);
    }
    
    
    
    
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
        String op = e.getActionCommand();
        
        switch(op){
        //COMANDOS ACT1
            case "OPCION1":
                mensajeRespuesta(0);
                break;

            case "OPCION2":
                mensajeRespuesta(1);
                break;

            case "OPCION3":
                mensajeRespuesta(2);
                break;
            case "SIGUIENTE1":
                siguientePregunta();
                break;

            case "VOLVER MENU":
                volverMenu();
                break;
                
            //COMANDOS ACT2
            //COMANDOS ACT3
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
    
    
    
     public void preguntasCap1() {
        ActividadMultiple pregunta = (ActividadMultiple) modelo.obtenerPregunta(0, indicePregunta);

        vistaAct1.mostrarPregunta(
                pregunta.getEnunciado(),
                pregunta.getOpciones(),
                indicePregunta + 1,
                5
        );
    }
    
    private void mensajeRespuesta(int opcionSeleccionada) {
        if (preguntaRespondida == true) {
            return;
        }

        ActividadMultiple pregunta = (ActividadMultiple) modelo.obtenerPregunta(0, indicePregunta);

        String respuesta = pregunta.getOpciones()[opcionSeleccionada];
        vistaAct1.habilitarOpciones(false);
        if (pregunta.validarRespuesta(respuesta)) {

            ReproductorSonido.reproducir("correcto.mp3");
            JOptionPane.showMessageDialog(vistaAct1,
                    "¡La respuesta es correcta!");

        } else {
            ReproductorSonido.reproducir("incorrecto.mp3");
            JOptionPane.showMessageDialog(vistaAct1,
                    "La respuesta es incorrecta.");

        }
        
        preguntaRespondida = true;
        
    }
    
    private void siguientePregunta() {

        if (preguntaRespondida == false) {
            JOptionPane.showMessageDialog(vistaAct1,
                    "Primero debes responder la pregunta.");
            return;
        }

        if (indicePregunta < finPregunta) {
            vistaAct1.habilitarOpciones(true);
            indicePregunta++;
            preguntaRespondida = false;
            preguntasCap1();

        } else {

            JOptionPane.showMessageDialog(vistaAct1,
                    "¡Felicidades! Terminaste las 5 preguntas.");

        }
    }

    
}
