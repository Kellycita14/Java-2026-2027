package unidad1.repaso.repaso_pre_examen;

public class Ejercicio5 {
    static void main() {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 4, 4};
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] > max) {
                max = cantidades[i];
            }
        }

        System.out.println("Productos de los que hay más unidades...");

        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] == max){
                System.out.println(produtos[i] + ": " + cantidades[i] + " unidades");
            }
        }
    }
}