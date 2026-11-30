/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author kaysc
 */
public class Libro {

    private ArrayList<Pagina> paginas = new ArrayList<>();
    private PaginaActividad[][] preguntas = new PaginaActividad[3][5];
    private int[][] historial = new int[3][15];
    private ArrayList<String> resultados = new ArrayList<>();
    private int intentos = 0;

    public Libro() {
        mostrarHistoria();
        cargarActividades();
    }

    public void mostrarHistoria() {

        paginas.add(new PaginaInformativa(
                "En lo más alto de las nubes"
                + "\nvive Mamá Arcoíris, una gata mágica"
                + "\ncuyo pelaje lleva en su pelaje"
                + "\nlos colores del arcoíris."
                + "\n\nElla tiene tres pequeños hijitos"
                + "\nToronja, Limón y Uva."
                + "\nJunto a ellos, salta de nube en"
                + "\nnube formando arcoíris por todo"
                + "\nel cielo", "Introducción",
                1));

        paginas.add(new PaginaInformativa(
                "Mientras juegan, Mamá Arcoíris les "
                + "\nenseña sobre los colores en "
                + "\nsus pelajes. Como cada uno lleva"
                + "\nun color primario y uno secundario."
                + "\n\nLes dice que el rojo, el amarillo "
                + "\ny el azul son los primarios que "
                + "\nal unirse, forman los secundarios "
                + "\nnaranja, verde y morado.","Introducción", 2));

        paginas.add(new PaginaInformativa(
                "También les habla de cómo los"
                + "\ncolores que recuerdan al sol, al"
                + "\nfuego y a la alegría como el rojo, "
                + "\nel naranja y el amarillo se los "
                + "\nconoce como cálidos. Mientras"
                + "\nque los que recuerdan al agua, "
                + "\nal bosque y a la calma, como el "
                + "\nverde, el azul y el morado se los"
                + "\nllama colores fríos","Introducción", 3));

        paginas.add(new PaginaInformativa(
                "Una tarde, un viento travieso "
                + "\ndispersó a sus tres hijitos por "
                + "\nlos jardines de la Tierra. "
                + "\nMuy preocupada, Mamá Arcoíris "
                + "\nbajó por un rayo de luz para "
                + "\nrescatarlos","Introducción", 4));

        paginas.add(new PaginaInformativa(
                "En un huerto soleado lleno de"
                + "\n fresas y mandarinas encontró a"
                + "\nToronja"
                + "\n\nSu pelaje ROJO y NARANJA  "
                + "\nbrillaba como el atardecer. ", "Capítulo 1: "
                + "\nEl rastro cálido de Toronja", 5));

        paginas.add(new PaginaInformativa(
                "Mamá Arcoíris lo llamó desde "
                + "\nlejos, y agarró una mandarina "
                + "\npara recordarle que el precioso"
                + "\ncolor del fruto era el mismo "
                + "\nque había en su pelaje. "
                + "\nTambién le indicó que el rojo de"
                + "\nlas fresas y el amarillo del "
                + "\nsol formaban este color","Capítulo 1: "
                + "\nEl rastro cálido de Toronja", 6));

        paginas.add(new PaginaInformativa(
                "¡Toronja feliz de aprender algo "
                + "\nnuevo subió al lomo de mamá"
                + "\nArcoiris para buscar a sus "
                + "\nhermanos!", "Capítulo 1: "
                + "\nEl rastro cálido de Toronja", 7));

        paginas.add(new PaginaInformativa(
                "Junto a Toronja, Mamá Arcoíris "
                + "\nllegó a un prado lleno de"
                + "\ngirasoles y árboles frondosos."
                + "\nEscondido entre las hojas de "
                + "\nun limonero escuchó un dulce"
                + "\nmaullido: ¡era LIMÓN!"
                + "\n\nSu pelaje amarillo y verde "
                + "\nse confundía con el pasto fresco.", "Capítulo 2: "
                + "\nLa travesura de Limón", 8));

        paginas.add(new PaginaInformativa(
                "Mamá Arcoíris lo abrazó feliz"
                + "\ny le explicó que su pelaje verde "
                + "\ncomo el pasto es un color "
                + "\nsecundario que nace de la "
                + "\ncombinación del amarillo de "
                + "\n los girasoles y el azul que hay"
                + "\nen el cielo", "Capítulo 2: "
                + "\nLa travesura de Limón", 9));

        paginas.add(new PaginaInformativa(
                "Limón encantado, se llevó un "
                + "\ngirasol para acompañarlos y "
                + "\ncontinuar con la búsqueda", "Capítulo 2: "
                + "\nLa travesura de Limón", 10));

        paginas.add(new PaginaInformativa(
                "Al caer la tarde, junto a un lago"
                + "\ntranquilo y un jardín de lavandas,"
                + "\nMamá Arcoíris encontró al más "
                + "\npequeño acurrucado mirando las "
                + "\nestrellas. "
                + "\n\nSu pelaje azul y morado"
                + "\nbrillaba bajo la luna.", "Capítulo 3: "
                + "\nEl sueño nocturno de Uva", 11));

        paginas.add(new PaginaInformativa(
                "Sus hermanitos saltaron contentos"
                + "\nde verlo, y mientras Uva "
                + "\ntomaba una flor de recuerdo, "
                + "\nsu madre le decía que el color"
                + "\nmorado de la lavanda surge de la"
                + "\ncombinación del azul y el rojo", "Capítulo 3: "
                + "\nEl sueño nocturno de Uva", 12));

        paginas.add(new PaginaInformativa(
                "Con sus tres hijos reunidos, "
                + "\nvolvieron juntos a las nubes"
                + "\na formar el gran Miau-rcoiris", "Capítulo 3: "
                + "\nEl sueño nocturno de Uva", 13));

    }
    
    public PaginaInformativa obtenerCap(int indice){
        return (PaginaInformativa)paginas.get(indice); // ArrayList y polimorfismo
    }

    public void cargarActividades() {

        String[] opciones1 = {"Azul y Amarillo", "Rojo y Amarillo", "Rojo y Azul"};
        String[] opciones2 = {"Rojo, Amarillo y Azul", "Naranja, Verde y Morado", "Rojo, Naranja y Amarillo"};
        String[] opciones3 = {"Ambos son colores cálidos", "Ambos son colores fríos", "El azul es cálido y el morado es frío"};
        String[] opciones4 = {"Morado", "Naranja", "Verde"};
        String[] opciones5 = {"Toronja", "Limón", "Uva"};

        preguntas[0][0] = new ActividadMultiple(opciones1, "Rojo y Amarillo", "¿Qué combinación de colores crea el color naranja del pelaje de Toronja?", "Selecciona la respuesta segun la historia", 1);
        preguntas[0][1] = new ActividadMultiple(opciones2, "Rojo, Amarillo y Azul", "¿Cuál grupo contiene los colores primarios?", "Selecciona la respuesta segun la historia", 2);
        preguntas[0][2] = new ActividadMultiple(opciones3, "Ambos son colores fríos", "¿Cómo se clasifican los colores del pelaje de Uva según su temperatura?", "Selecciona la respuesta segun la historia", 3);
        preguntas[0][3] = new ActividadMultiple(opciones4, "Verde", "¿Qué color nace al mezclar el amarillo del sol con el azul del océano?", "Selecciona la respuesta segun la historia", 4);
        preguntas[0][4] = new ActividadMultiple(opciones5, "Limón", "¿Qué gatito tiene en su pelaje un color cálido y un color frío?", "Selecciona la respuesta segun la historia", 5);

        preguntas[1][0] = new ActividadVerdaderoFalso(true, "El color rojo del pelaje de Toronja es un color cálido y primario", "Indique si el enunciado es verdadero o falso", 6);
        preguntas[1][1] = new ActividadVerdaderoFalso(false, "El color morado del pelaje de Uva es un color primario", "Indique si el enunciado es verdadero o falso", 7);
        preguntas[1][2] = new ActividadVerdaderoFalso(true, "El verde es un color frío que se forma combinando amarillo y azul", "Indique si el enunciado es verdadero o falso", 8);
        preguntas[1][3] = new ActividadVerdaderoFalso(false, "Los colores cálidos son el azul, el verde y el morado", "Indique si el enunciado es verdadero o falso", 9);
        preguntas[1][4] = new ActividadVerdaderoFalso(true, "Los colores secundarios nacen al mezclar dos colores primarios", "Indique si el enunciado es verdadero o falso", 10);

        preguntas[2][0] = new ActividadArrastrar("Verde", "Frío", "El color verde es...", "Clasifica los colores en cálidos o fríos", 11);
        preguntas[2][0] = new ActividadArrastrar("Rojo", "Cálido", "El rojo verde es...", "Clasifica los colores en cálidos o fríos", 12);
        preguntas[2][0] = new ActividadArrastrar("Amarillo", "Cálido", "El color amarillo es...", "Clasifica los colores en cálidos o fríos", 13);
        preguntas[2][0] = new ActividadArrastrar("Azul", "Frío", "El color azul es...", "Clasifica los colores en cálidos o fríos", 14);
        preguntas[2][0] = new ActividadArrastrar("Naranja", "Cálido", "El color naranja es...", "Clasifica los colores en cálidos o fríos", 15);

    }

    public PaginaActividad obtenerPregunta(int tipo, int numero) {
        return preguntas[tipo][numero];
    }

    public void guardarResultado(String resultado) {
        resultados.add(resultado);
    }

    public ArrayList<String> obtenerResultados() {
        return resultados;
    }

}
