package ej3R7;

import java.util.Scanner;

/**
 * Clase principal que permite interactuar con el usuario para gestionar dos jarras.
 * 
 * El programa solicita las capacidades de dos jarras (A y B) y permite realizar
 * distintas operaciones mediante un menú:
 * - Llenar jarra
 * - Vaciar jarra
 * - Volcar contenido entre jarras
 * - Mostrar estado de las jarras
 * - Salir mostrando el total de agua consumida
 */
public class PrincipalJarra {

    /**
     * Objeto Scanner para leer datos desde teclado.
     */
    private static Scanner teclado = new Scanner(System.in);

    /**
     * Método principal del programa.
     * 
     * Se encarga de:
     * - Solicitar las capacidades de las jarras
     * - Crear las jarras A y B
     * - Mostrar un menú interactivo
     * - Ejecutar acciones según la opción seleccionada
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        double capacidad;
        int seleccion = 0;
        char seleccionJarra;

        try {
            System.out.println("Introduzca la cantidad de agua de la primera jarra: ");
            capacidad = Double.parseDouble(teclado.nextLine());
            Jarra jarraA = new Jarra(capacidad);

            System.out.println("Introduzca la cantidad de agua de la segunda jarra: ");
            capacidad = Double.parseDouble(teclado.nextLine());
            Jarra jarraB = new Jarra(capacidad);

            do {
                try {
                    mostrarOpciones();
                    seleccion = solicitarOpcion();

                    switch (seleccion) {
                        case 1:
                            System.out.println("Llenar: ");
                            seleccionJarra = solicitarjarra();
                            break;

                        case 2:
                            System.out.println("Vaciar: ");
                            seleccionJarra = solicitarjarra();
                            break;

                        case 3:
                            jarraA.volcarContenido(jarraB);
                            break;

                        case 4:
                            jarraB.volcarContenido(jarraA);
                            break;

                        case 5:
                            System.out.println("Jarra A: " + jarraA.toString());
                            System.out.println("Jarra B: " + jarraB.toString());
                            System.out.println("Total agua consumida: " + Jarra.getAguaConsumida());
                            System.out.println(Jarra.getGeneradorNumerosJarra());
                            break;
                    }

                } catch (JarraException e) {
                    System.out.println(e.getMessage());
                }

            } while (seleccion != 6);

        } catch (JarraException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Muestra por pantalla el menú de opciones disponibles.
     */
    private static void mostrarOpciones() {
        System.out.println("1. Llenar jarra\n" +
                           "2. Vaciar jarra\n" +
                           "3. Volcar A en B\n" +
                           "4. Volcar B en A\n" +
                           "5. Mostrar información jarras\n" +
                           "6. Salir y mostrar galones llenados\n");
    }

    /**
     * Solicita al usuario una opción del menú.
     * 
     * Se repite hasta que el usuario introduce un número válido entre 1 y 6.
     * 
     * @return La opción seleccionada por el usuario
     */
    private static int solicitarOpcion() {
        int opcion;

        do {
            System.out.println("Seleccione una opcion: ");
            opcion = Integer.parseInt(teclado.nextLine());
        } while (opcion < 1 || opcion > 6);

        return opcion;
    }

    /**
     * Solicita al usuario que seleccione una jarra (A o B).
     * 
     * Convierte la entrada a mayúscula y valida que sea correcta.
     * 
     * @return 'A' o 'B' según la elección del usuario
     */
    private static char solicitarjarra() {
        char jarra;

        do {
            System.out.println("Elige la jarra (A/B): ");
            jarra = teclado.nextLine().toUpperCase().charAt(0);
        } while (jarra != 'A' && jarra != 'B');

        return jarra;
    }
}