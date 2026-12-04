package unidad1.repaso.repaso_pre_examen;

import java.util.Scanner;

public class Ejercicio3 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        int jugador, partidos, num_goles = 0, suma = 0;
        System.out.println("Introduce el número de jugadores: ");
        jugador = teclado.nextInt();
        System.out.println("Introduce el número de partidos: ");
        partidos = teclado.nextInt();

        System.out.println("Introduce el número de goles de cada jugador...");
        for (int i = 1; i <= jugador; i++) {
            for (int j = 1; j <= partidos; j++) {
                System.out.print("Jugador " + i);
                System.out.print(", Partido " + j + ": ");
                num_goles = teclado.nextInt();
                suma += num_goles;
            }
        }
        System.out.println("Total de goles: " + suma);
    }
}