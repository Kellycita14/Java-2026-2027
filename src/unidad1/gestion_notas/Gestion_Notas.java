package unidad1.gestion_notas;

public class Gestion_Notas {
    static void main(String[] args) {

        String[] nombres = {
                "Ana", "Carlos", "Lucia", "Pedro",
                "Marta", "David", "Elena", "Pablo"
        };

        double[] notas = {
                7.5, 4.2, 8.8, 5.5, 3.7, 6.0, 9.2, 4.8
        };

        // 1. Mostrar todos los alumnos
        System.out.println("--- LISTADO DE ALUMNOS ---");
        mostrar_alumnos(nombres, notas, Integer.MIN_VALUE, Integer.MAX_VALUE);

        // 2. Mostrar los alumnos aprobados
        System.out.println("\n--- ALUMNOS APROBADOS ---");
        mostrar_alumnos_aprobados(nombres, notas);

        // 3. Mostrar los alumnos suspensos
        System.out.println("\n--- ALUMNOS SUSPENSOS ---");
        mostrar_alumnos_suspensos(nombres, notas);

        // Mejora 1-3
        // Llamada para mostrar todos
        System.out.println("\n--- LISTADO DE ALUMNOS ---");
        mostrar_alumnos(nombres, notas, 0, 10);
        // Llamada para mostrar aprobados
        System.out.println("\n--- ALUMNOS APROBADOS ---");
        mostrar_alumnos(nombres, notas, 5, 10);
        // Llamada para mostrar suspensos
        System.out.println("\n--- ALUMNOS SUSPENSOS ---");
        mostrar_alumnos(nombres, notas, 0, 4.99);

        // 4. Calcular la nota media
        System.out.println("\n--- NOTA MEDIA ---");
        System.out.println(mostrar_media(notas));

        // 5. Obtener la nota máxima
        System.out.println("\n--- NOTA MÁXIMA ---");
        System.out.println(nota_maxima(notas));

        // 6. Contar los alumnos aprobados
        System.out.println("\n--- NÚMERO DE APROBADOS ---");
        System.out.println(contar_aprobados(notas));

        // 7. Comprobar si todos han aprobado
        System.out.println("\n--- TODOS HAN APROBADO ---");
        System.out.println(comprobar_aprobados(notas));

        // 8. Buscar un alumno
        System.out.println("\n--- BUSCAR ALUMNO ---");
        int posicion = buscar_alumno(nombres, "Lucia");
        if (posicion != -1) {
            System.out.println(nombres[posicion] + " está en la posición " + posicion);
        } else {
            System.out.println("Alumno no encontrado");
        }

        // 9. Consultar la nota de un alumno
        System.out.println("\n--- CONSULTAR NOTA ---");
        double nota = consultar_nota(nombres, notas, "Lucia");

        if (nota != -1) {
            System.out.println("Nota de Lucia: " + nota);
        } else {
            System.out.println("Alumno no encontrado");
        }

        // 10. Modificar la nota de un alumno
        System.out.println("\n--- MODIFICAR NOTA ---");
        boolean modificada = modificar_nota(
                nombres, notas, "Carlos", 6.5);

        if (modificada) {
            System.out.println("Nota modificada correctamente");
        } else {
            System.out.println("No se ha podido modificar la nota");
        }

        // 11. Incrementar todas las notas
        System.out.println("\n--- LISTADO DESPUÉS DEL INCREMENTO ---");
        incrementar_nota(notas, 0.5);
        mostrar_alumnos(nombres, notas,  Integer.MIN_VALUE, Integer.MAX_VALUE);

        // 12. Calcular el porcentaje de aprobados
        System.out.println("\n--- PORCENTAJE DE APROBADOS ---");
        System.out.println(porcentaje_aprobados(notas) + "%");

        // 13. Contar las notas superiores a 7
        System.out.println("\n--- NOTAS SUPERIORES A 7 ---");
        System.out.println(contar_superiores(notas, 7));

        // 14. Obtener la nota de una posición
        System.out.println("\n--- CONSULTAR NOTA POR POSICIÓN ---");
        System.out.println(obtener_nota(notas, 3));
    }


    // IMPLEMENTA AQUÍ LOS MÉTODOS NECESARIOS

    static void mostrar_alumnos(String[] alumnos, double[] notas) {
        for (int i = 0; i < alumnos.length; i++) {
            System.out.println("\t" + alumnos[i] + ": " + notas[i]);
        }
    }

    static void mostrar_alumnos(String[] alumnos, double[] notas, double min, double max) {
        for (int i = 0; i < alumnos.length; i++) {
            if (notas[i] >= min && notas[i] < max) {
                System.out.println(alumnos[i] + ": " + notas[i]);
            }
        }
    }

    static void mostrar_alumnos_aprobados(String[] alumnos, double[] notas) {
        for (int i = 0; i < alumnos.length; i++) {
            if (notas[i] >= 5) {
                System.out.println(alumnos[i] + ": " + notas[i]);
            }
        }
    }

    static void mostrar_alumnos_suspensos(String[] alumnos, double[] notas) {
        for (int i = 0; i < alumnos.length; i++) {
            if (notas[i] < 5) {
                System.out.println(alumnos[i] + ": " + notas[i]);
            }
        }
    }

    static double mostrar_media(double[] notas) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE, suma = 0;
        double media;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > max) {
                max = (int) notas[i];
            }

            if (notas[i] < min) {
                min = (int) notas[i];
            }
            suma = (int) (suma + notas[i]);
        }
        media = (double) suma / notas.length;
        return media;
    }

    static double nota_maxima(double[] notas) {
        double max = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] >= 5) {
                max = notas[i];
            }
        }
        return max;
    }

    static int contar_aprobados(double[] notas) {
        int contador = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 5) {
                contador++;
            }
        }
        return contador;
    }

    static boolean comprobar_aprobados(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < 5) {
                return false;
            }
        }
        return true;
    }

    static int buscar_alumno(String[] alumnos, String nombre) {
        for (int i = 0; i < alumnos.length; i++) {
            if (alumnos[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    static double consultar_nota(String[] nombres, double[] notas, String nombre) {
        int posicion = buscar_alumno(nombres, nombre);
        if (posicion == -1) {
            return -1;
        }
        return notas[posicion];
    }

    static boolean modificar_nota(String[] nombres, double[] notas, String nombre, double nueva_nota){
        int posicion = buscar_alumno(nombres, nombre);
        if (nueva_nota < 0 || nueva_nota > 10) {
            return  false;
        }

        if (posicion == -1) {
            return false;
        }

        notas[posicion] = nueva_nota;
        return  true;
    }

    static void incrementar_nota(double[] notas, double incremento) {
        for (int i = 0; i < notas.length; i++) {
           notas[i] = Math.min(10, notas[i] + incremento);
        }
    }

    static double porcentaje_aprobados(double[] notas) {
        int porcentaje;
        porcentaje = (int) (contar_aprobados(notas) * 100.0 / notas.length);
        return porcentaje;
    }

    static int contar_superiores(double[] notas, double nota_referencia) {
        int contador = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > nota_referencia) {
                contador++;
            }
        }
        return contador;
    }

    static double obtener_nota(double[] notas, int posicion) {
        if (posicion < 0 || posicion >= notas.length) {
            return -1;
        }
        return notas[posicion];
    }
}