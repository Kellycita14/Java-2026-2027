package unidad1.repaso.repaso_pre_examen;

import java.util.Scanner;

public class Ejercicio4 {
    static void main() {
        int numero;
        Scanner teclado = new Scanner(System.in);

        do {
            System.out.print("Introduce un número (0 para terminar): ");
            numero = teclado.nextInt();

            if (numero != 0) {
                for (int i = numero; i >= 0; i--) {
                    if (i > 0) {
                        System.out.print(i + ",");
                    } else {
                        System.out.print(i + " ");
                    }
                }
            }
            System.out.println();
        }while (numero != 0);
        System.out.println("Fin del programa.");
    }
}