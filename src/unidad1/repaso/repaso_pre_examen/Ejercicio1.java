package unidad1.repaso.repaso_pre_examen;

public class Ejercicio1 {
    static void main() {
        int dinero = 1, suma = 0;
        int [] ahorro = new int[30];

        for (int i = 0; i < ahorro.length; i++) {
            ahorro[i] = dinero;
            dinero++;
            suma += ahorro[i];
            System.out.println("Día " + (i + 1) + ": " + ahorro[i] + "€ ");
        }

        System.out.println("Total ahorrado: " + suma + "€");
    }
}