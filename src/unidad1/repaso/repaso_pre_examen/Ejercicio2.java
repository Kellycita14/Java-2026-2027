package unidad1.repaso.repaso_pre_examen;


public class Ejercicio2 {
    static void main() {
        int [] ahorro = new int[5];
        int dinero = 3, suma = 0, semana = 0;

        for (int i = 0; i < ahorro.length; i++) {
            ahorro[i] = dinero * (i + 1);
            suma += ahorro[i];
            System.out.println("Semana " + (i + 1) + ": " + ahorro[i] + " € ");
            semana++;
        }
        System.out.println("Total ahorrado: " + suma + " €");
        System.out.println("O neno pode mercar o xoguete despois de " + semana + " semanas.");
    }
}