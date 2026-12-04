package unidad1.repaso.repaso_pre_examen;

public class Ejercicio8 {
    static void main() {
        final int MAXCLIENTES = 100;
        String lista_clientes = "juan garcía, 1234, juan@gmail.com;" + "María pérez, 5678, maria@gmail.com";
        String[][] tabla_clientes = new String[MAXCLIENTES][3];
        String[] clientes = lista_clientes.split(";");

        System.out.println("Analizando lista de clientes...");



        for (int i = 0; i < clientes.length; i++) {
            String[] datos = clientes[i].split(",");
            tabla_clientes[i][0] = datos[0].trim().toUpperCase();
            tabla_clientes[i][1] = datos[1].trim();
            tabla_clientes[i][2] = datos[2].trim().toLowerCase();
        }

        System.out.println("Lista de clientes creada:");

        int i = 0;
        while (i < tabla_clientes.length && tabla_clientes[i][0] != null) {
            System.out.println("\t'Nombre: " + tabla_clientes[i][0] + "' - 'Identificador: " + tabla_clientes[i][1] + "' - 'Email: " + tabla_clientes[i][2] + "'");
            i++;
        }
    }
}