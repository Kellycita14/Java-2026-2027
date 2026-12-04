package unidad1.repaso.repaso_pre_examen;

import java.util.Scanner;

public class Ejercicio7 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        double[] prezos = {1.05, 1.12, 0.35, 7.50};

        String producto, nombre;
        int cantidad;

        System.out.println("Lista de la compra...");
        System.out.print("Nombre del producto (FIN para terminar): ");
        producto = teclado.nextLine();

        double total = 0;

        while (!producto.equalsIgnoreCase("FIN")) {
            int i = 0, posicion = -1;
            while (i < produtos.length && posicion == -1) {
                if (produtos[i].equalsIgnoreCase(producto)) {
                    posicion = i;
                }
                i++;
            }

            if (posicion == -1) {
                System.out.println("Producto no encontrado...");
            } else {
                System.out.print("Cantidad: ");
                cantidad = teclado.nextInt();
                teclado.nextLine();
                if (cantidad < 1 || cantidad > cantidades[posicion]) {
                    System.out.println("Cantidad no válida...");
                } else {
                    cantidades[posicion] -= cantidad;
                    total += cantidad * prezos[posicion];
                }
            }

            System.out.print("Nombre del producto (FIN para terminar): ");
            producto = teclado.nextLine();
        }
        System.out.println("Total a pagar: " + total + "€");
    }
}