/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.ActividadArrastrar;
import modelo.ActividadMultiple;
import modelo.ActividadVerdaderoFalso;
import modelo.Libro;
import modelo.PaginaActividad;
import modelo.Progreso;
import vista.GUI_ActividaDeArrastrar;
import vista.GUI_ActividadVoF;
import vista.GUI_ActividadPreguntaMulti;
import vista.GUI_Menu;

/**
 *
 * @author Usuario
 */
public class ControladorActividades implements ActionListener {

    private GUI_Menu vistaMenu;
    private GUI_ActividadPreguntaMulti vistaActividad;
    private GUI_ActividadVoF vistaVoF;
    private Libro modelo;
    private Progreso progreso;
    private GUI_ActividaDeArrastrar vistaArrastrar;
    
    
    private int numeroCapitulo;
    private int indicePregunta;
    private boolean preguntaRespondida;
    private boolean recorridoActividades;

    public ControladorActividades(GUI_Menu vistaMenu, Libro modelo, Progreso progreso, int numeroCapitulo) {
        this.vistaMenu = vistaMenu;
        this.modelo = modelo;
        this.progreso = progreso;
        this.numeroCapitulo = numeroCapitulo;
        indicePregunta = 0;
        preguntaRespondida = false;
        recorridoActividades= false;

        asignarActivi();
    }

    public void setRecorridoActividades(boolean recorridoActividades) {
        this.recorridoActividades = recorridoActividades;
    }
    
    

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();

        switch (op) {
            case "OPCION1":
                responderPregunta(0);
                break;
            case "OPCION2":
                responderPregunta(1);
                break;
            case "OPCION3":
                responderPregunta(2);
                break;
            case "SIGUIENTE":
                siguientePregunta();
                break;

            case "VERDADERO":
                responderPregunta(0);
                break;
            case "FALSO":
                responderPregunta(1);
                break;
            case "VOLVER MENU":
                volverMenu();
                break;

            case "RESPONDER_ARRASTRE":
                responderArrastre();
                break;
        }
    }

    public void abrirActividad() {
        mostrarPregunta();

        if (numeroCapitulo == 1) {

            vistaVoF.setLocationRelativeTo(null);
            vistaVoF.setVisible(true);

        } else if (numeroCapitulo == 2) {

            vistaArrastrar.setLocationRelativeTo(null);
            vistaArrastrar.setVisible(true);

        } else {

            vistaActividad.setLocationRelativeTo(null);
            vistaActividad.setVisible(true);
        }
    }

    public void asignarActivi() {
        if (numeroCapitulo == 1) {

            vistaVoF = new GUI_ActividadVoF();
            vistaVoF.btnCapitulo3(this);

        } else if(numeroCapitulo ==2){

            vistaArrastrar = new GUI_ActividaDeArrastrar();
            vistaArrastrar.btnCapitulo2Multi(this);

        } else {
            vistaActividad = new GUI_ActividadPreguntaMulti();
            vistaActividad.btnCapitulo1(this);
        }
    }

    public void mostrarPregunta() {

        PaginaActividad pregunta
                = modelo.obtenerPregunta(numeroCapitulo, indicePregunta);

        if (numeroCapitulo == 2) {

            ActividadArrastrar arrastrar = (ActividadArrastrar) pregunta;

            vistaArrastrar.mostrarPregunta(pregunta.getEnunciado(),arrastrar.getElemento());
            

        } else {

            String[] opciones;
            String enunciado = pregunta.getEnunciado();

            if (numeroCapitulo == 0) {

                ActividadMultiple multiple = (ActividadMultiple) pregunta;
                opciones = multiple.getOpciones();

            } else {

                opciones = new String[]{"Verdadero", "Falso"};
            }

            if (numeroCapitulo == 1) {

                vistaVoF.mostrarPregunta(enunciado);
                vistaVoF.habilitarOpciones(true, false);

            } else {

                vistaActividad.mostrarPregunta(
                        enunciado, opciones, indicePregunta + 1, 5);

                vistaActividad.habilitarOpciones(true);
            }
        }

        preguntaRespondida = false;
    }

    public void responderPregunta(int opcionSeleccionada) {
        if (comprobarLimite()) {
            return;
        };
        
        if (preguntaRespondida) {
            return;
        }

        PaginaActividad pregunta = modelo.obtenerPregunta(numeroCapitulo, indicePregunta);
        String respuesta;
        boolean correcta;
        

        if (numeroCapitulo == 0) {
            ActividadMultiple multiple = (ActividadMultiple) pregunta;
            respuesta = multiple.getOpciones()[opcionSeleccionada];
            correcta = multiple.validarRespuesta(respuesta);
        } else if (numeroCapitulo == 1) {
            ActividadVerdaderoFalso verdaderoFalso = (ActividadVerdaderoFalso) pregunta;
            if (opcionSeleccionada == 0) {
                respuesta = "Verdadero";
            } else {
                respuesta = "Falso";
            }
            correcta = verdaderoFalso.validarRespuesta(respuesta);
        } else {
            ActividadArrastrar arrastrar = (ActividadArrastrar) pregunta;
            if (opcionSeleccionada == 0) {
                respuesta = arrastrar.getElemento() + ":Cálido";
            } else {
                respuesta = arrastrar.getElemento() + ":Frío";
            }
            correcta = arrastrar.validarRespuesta(respuesta);
        }

        progreso.registrarRespuesta(correcta);
        if (numeroCapitulo == 1) {

            vistaVoF.habilitarOpciones(false, true);
//            vistaVoF.habilitarSiguiente(true);

        } else {

            vistaActividad.habilitarOpciones(false);

        }
        preguntaRespondida = true;
        
        

        if (correcta) {
            ReproductorSonido.reproducir("correcto.mp3");
            JOptionPane.showMessageDialog(vistaActividad, "¡La respuesta es correcta!");
            
        } else {
            ReproductorSonido.reproducir("incorrecto.mp3");
            JOptionPane.showMessageDialog(vistaActividad, "¡La respuesta es incorrecta! "+"\n\n" +pregunta.getPista());
            
        }
      
        
    }

    public void siguientePregunta() {
        if (!preguntaRespondida) {

            if (numeroCapitulo == 1) {

                JOptionPane.showMessageDialog(
                        vistaVoF,
                        "Primero debes responder la pregunta.");

            } else if (numeroCapitulo == 2) {

                JOptionPane.showMessageDialog(
                        vistaArrastrar,
                        "Primero debes responder la pregunta.");

            } else {

                JOptionPane.showMessageDialog(
                        vistaActividad,
                        "Primero debes responder la pregunta.");
            }

            
            return;
            
        }
        if (indicePregunta < 4) {
            indicePregunta++;
            mostrarPregunta();
        } else {
            terminarCapitulo();
        }
    }

    public void terminarCapitulo() {
        if (numeroCapitulo == 1) {
            vistaVoF.dispose();

        } else if (numeroCapitulo == 2) {
            vistaArrastrar.dispose();

        } else {
            vistaActividad.dispose();
        }
        ReproductorSonido.reproducir("capitulo_completado.mp3");
        JOptionPane.showMessageDialog(
                vistaMenu,
                "¡Terminaste las preguntas del capítulo "
                + (numeroCapitulo + 1) + "!"
        );

//        if (numeroCapitulo < 2) {
//
//            ControladorCaps historia = new ControladorCaps(
//                    vistaMenu, modelo, progreso, numeroCapitulo + 1);
//
//            historia.abrirCapitulo();
        if (numeroCapitulo < 2) {

            if (recorridoActividades) {

                ControladorActividades actividades
                        = new ControladorActividades(
                                vistaMenu, modelo, progreso, numeroCapitulo + 1);

                actividades.setRecorridoActividades(true);
                actividades.abrirActividad();

            } else {

                ControladorCaps historia = new ControladorCaps(
                        vistaMenu, modelo, progreso, numeroCapitulo + 1);

        historia.abrirCapitulo();
    }

        } else {

            ControladorResultados resultados
                    = new ControladorResultados(vistaMenu, modelo, progreso);

            resultados.abrirResultados();
        }
    }

    public void volverMenu() {
        if (numeroCapitulo == 1) {
            vistaVoF.dispose();

        } else if (numeroCapitulo == 2) {
            vistaArrastrar.dispose();

        } else {
            vistaActividad.dispose();
        }

        vistaMenu.setLocationRelativeTo(null);
        vistaMenu.setVisible(true);
    }
    
    public void responderArrastre() {
        if (comprobarLimite()) {
            return;
        }
        PaginaActividad pregunta
                = modelo.obtenerPregunta(numeroCapitulo, indicePregunta);

        ActividadArrastrar arrastrar = (ActividadArrastrar) pregunta;

        String respuesta = vistaArrastrar.obtenerRespuesta();

        boolean correcta = arrastrar.validarRespuesta(respuesta);

        progreso.registrarRespuesta(correcta);

        preguntaRespondida = true;

        if (correcta) {

            ReproductorSonido.reproducir("correcto.mp3");

            JOptionPane.showMessageDialog(
                    vistaArrastrar,
                    "¡La respuesta es correcta!");

        } else {

            ReproductorSonido.reproducir("incorrecto.mp3");

            JOptionPane.showMessageDialog( vistaArrastrar,"¡La respuesta es incorrecta!"+ "\n\n"+pregunta.getPista());
                   
         
        }
        
        
    }

    private boolean comprobarLimite() {

        if (progreso.obtenerRespondidas() >= 15) {

            JOptionPane.showMessageDialog(
                    null,
                    "¡Ya registraste las 15 preguntas!\n\n"
                    + "Si deseas hacer de nuevo las actividades"
                            + " debes salir y volver a entrar al libro para volver a jugar."
            );

            return true;
        }

        return false;
    }

}
