package unidad1.repaso.repaso_pre_examen;

import java.util.Scanner;

public class Ejercicio6 {
    static void main() {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        Scanner teclado = new Scanner(System.in);
        String nombre;
        System.out.println("Modificación de stock...");
        System.out.print("Introduce el nombre del producto: ");
        nombre = teclado.nextLine();
        int i = 0, posicion = -1, cantidad;

        while (i < produtos.length && posicion == -1){
            if (produtos[i].equalsIgnoreCase(nombre)) {
                posicion = i;
            }
            i++;
        }

        if (posicion == -1){
            System.out.print("Producto no encontrado");
        }else {
            System.out.print("Introduce la nueva cantidad (0-100): ");
            cantidad = teclado.nextInt();
            while (cantidad < 0 || cantidad > 100){
                System.out.print("Introduce la nueva cantidad: ");
                cantidad = teclado.nextInt();
            }
            cantidades[posicion] = cantidad;
            System.out.print("Cantidad modificada correctamente...");
        }
    }
}