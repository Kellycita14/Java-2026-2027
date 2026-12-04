package unidad1.repaso.repaso_pre_examen;

import java.util.Random;

public class Ejercicio9 {
    static void main() {
        int[] numeros = new  int[10];
        int valor = 5;
        int ceros = rellenar_array(numeros, valor);
        int ceros_array = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == 0){
                ceros_array++;
            }
        }

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("[" + numeros[i] + "]");
            if (i < numeros.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Ceros retornados por el método: " + ceros);
        System.out.println("Ceros que contiene el array: " + ceros_array);
    }

    static int rellenar_array(int[] numeros, int numero) {
        int contador = 0;
        Random aleatorios = new Random();
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = aleatorios.nextInt(numero + 1);
            if (numeros[i] == 0){
                contador++;
            }
        }
        return contador;
    }
}