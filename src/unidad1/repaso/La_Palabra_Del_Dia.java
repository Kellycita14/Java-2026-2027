package unidad1.repaso;

import java.util.Random;
import java.util.Scanner;

public class La_Palabra_Del_Dia {
    static final Scanner teclado = new Scanner(System.in);
    static final int MAX_INTENTOS = 5;
    static final String NEGRO = "\u001b[30m";
    static final String ROJO = "\u001b[31m";
    static final String VERDE = "\u001b[32m";
    static final String AMARILLO = "\u001b[33m";
    static final String AZUL = "\u001b[34m";
    static final String MAGENTA = "\u001b[35m";
    static final String CYAN = "\u001b[36m";
    static final String BLANCO = "\u001b[37m";
    static final String RESET = "\u001B[0m";

    static final String[] diccionario = {
            "amigo", "moras", "trozo", "andar", "arena",
            "barco", "beber", "fiera", "besos", "bolsa",
            "bruja", "burro", "cabra", "cacho", "campo",
            "canto", "carne", "carro", "casta", "cerdo",
            "llave", "lloro", "cinco", "clase", "balde",
            "comer", "costa", "cosas", "clavo", "curar",
            "muela", "echar", "facil", "dosis", "droga",
            "parva", "enano", "hacer", "decir", "farol",
            "farra", "hijos", "fondo", "horno", "fraga",
            "flota", "humea", "gaita", "garfa", "gasto",
            "gordo", "yerba", "varon", "lamer", "lance",
            "leche", "llevo", "libro", "largo", "fuego",
            "mayor", "malta", "marea", "medir", "mejor",
            "mismo", "mucho", "monte", "mover", "mujer",
            "nacer", "natal", "noche", "norte", "nunca",
            "oliva", "oreja", "pajas", "palma", "panza",
            "parar", "parte", "guijo", "peces", "muslo",
            "perro", "pesca", "piano", "picar", "plato",
            "pobre", "poder", "porta", "playa", "plato",
            "negro", "pulga", "deseo", "rabia", "radio",
            "rayar", "ramal", "chico", "rasca", "riego",
            "reino", "junto", "resto", "risco", "sabio",
            "sabor", "sacar", "salto", "santo", "secar",
            "selva", "razon", "cerro", "sonar", "dicha",
            "suave", "tarde", "techo", "temer", "suelo",
            "tirar", "tomar", "torre", "traje", "trigo",
            "canje", "valer", "vapor", "verde", "larva",
            "viaje", "vigia", "gente", "jugar", "sordo",
            "zorra"
    };

    static void main() {
        String[] tablero = new String[MAX_INTENTOS];
        String palabra_secreta;
        int num_intentos = 0;

        palabra_secreta = escoger_palabra(diccionario);
        do {
            mostrar_tablero(tablero,  palabra_secreta, num_intentos,false);
            tablero[num_intentos] = leer_intento(num_intentos);
            num_intentos++;
        } while (!juego_finalizado(tablero, palabra_secreta, num_intentos));
    }

    private static boolean juego_finalizado(String[] tablero, String palabra_secreta, int num_intentos) {
        if (palabra_secreta.equals(tablero[num_intentos - 1])) {
            mostrar_tablero(tablero, palabra_secreta, num_intentos, true);
            System.out.println("Enhorabuena, has ganado.");
            return true;
        }
        else if (num_intentos == MAX_INTENTOS){
            mostrar_tablero(tablero, palabra_secreta, num_intentos, true);
            System.out.println("Lo siento, has perdido.");
            return true;
        }
        return false;
    }

    private static String leer_intento(int num_intentos) {
        String intento;
        do {
            System.out.print("Intento " + (num_intentos + 1) + "? ");
            intento = teclado.nextLine();
        } while (intento.length() != 5);
        return intento.toUpperCase();
    }

    private static void mostrar_tablero(String[] tablero, String palabra_secreta, int intentos, boolean juego_finalizado) {
        System.out.println("\tADIVINA");
        System.out.println("LA PALABRA DEL DÍA");

        for (int i = 0; i < intentos; i++) {
            mostrar_intento(tablero[i], palabra_secreta);
        }

        if (!juego_finalizado) {
            System.out.println("\t_ _ _ _ _");
        }
    }

    private static void mostrar_intento(String intento, String palabra_secreta) {
        String color;
        char letra;

        System.out.print("\t");
        for (int i = 0; i < intento.length(); i++) {
            letra = intento.charAt(i);
            color = calcular_color(palabra_secreta, intento, i);
            System.out.print(color + letra + " " + RESET);
        }
        System.out.println();
    }

    private static String calcular_color(String palabra_secreta, String intento, int posicion) {
        int contador_secreta, contador_intento;
        String letra = intento.substring(posicion, posicion + 1);

        if (palabra_secreta.substring(posicion, posicion + 1).equals(letra)) {
            return VERDE;
        }else if (!palabra_secreta.contains(letra)){
            return RESET;
        }else {
            contador_secreta = palabra_secreta.length() - palabra_secreta.replaceAll(letra, "").length();
            contador_intento = intento.substring(posicion).length() - intento.substring(posicion).replaceAll(letra, "").length();
            if (contador_intento <= contador_secreta) {
                return AMARILLO;
            }
        }
        return RESET;
    }

    private static String escoger_palabra(String[] diccionario) {
        Random aleatorio = new Random();
        int posicion = aleatorio.nextInt(0, diccionario.length);
        return diccionario[posicion].toUpperCase();
    }
}