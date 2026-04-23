/*
 * 3. Crear una clase Jarra que utilizaremos para simular algunas de las acciones que podemos realizar
con una jarra. Cada jarra tiene una determinada capacidad (en litros). Además una jarra dispondrá de
una cantidad de agua que podrá ir variando a medida que realicemos operaciones con ellas. Las jarras
se crearán siempre vacías.
Las acciones que podremos realizar sobre una jarra son:
◦ Llenar la jarra por completo desde un grifo.
◦ Vaciarla por completo.
◦ Volcar el contenido de una jarra en otra.
Por ejemplo: Disponemos de dos jarras A y B de capacidades 7 y 4 litros respectivamente. Podemos llenar
la jarra A (no podemos echar menos del total de la jarra porque no sabríamos a ciencia cierta cuánta agua
tendría). Luego volcar A sobre B (no cabe todo por lo que en A quedan 3 litros y B está llena). Ahora vaciar B.
Después volver a volcar A sobre B. En esta situación, A está vacía y B tiene 3 litros.
Además se debe guardar en la clase Jarra el total de agua que se ha consumido llenando objetos Jarra.
Realizar un programa que cree dos jarras A y B (solicitando las capacidades por teclado) inicialmente
vacías. Después se realizará un menú que permita:

1. Llenar jarra: Se solicitará con la pregunta “¿Qué jarra desea llenar (A/B)?” y se llenará la jarra
correspondiente.
2. Vaciar jarra: Se realizará la pregunta “¿Qué jarra desea vaciar (A/ B)?” y se vaciará la jarra
correspondiente.
3. Volcar jarra A en B .
4. Volcar jarra B en A.
5. Ver estado de las jarras: Se mostrará la capacidad y el agua que contiene, tanto para la
jarra A como para la B.
6. Salir: Cuando salga debe mostrarse un mensaje que indique "El total de agua que se ha
gastado llenando jarras es XXX litros".
 */

package ej3R7;

import java.util.Scanner;

public class PrincipalJarra {

	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		double capacidad;
		int seleccion = 0;
		char seleccionJarra;
		// System.out.println(Jarra.getGeneradorNumerosJarra());
		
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
					switch(seleccion) {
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
				}catch(JarraException e) {
					System.out.println(e.getMessage());
				}
			}while(seleccion != 6);
			
			
		}
		catch(JarraException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	private static void mostrarOpciones() {
		System.out.println("1. Llenar jarra\n"+
						   "2. Vaciar jarra\n"+
						   "3. Volcar A en B\n"+
						   "4. Volcar B en A\n"+
						   "5. Mostrar información jarras\n"+
						   "6. Salir y mostrar galones llenados\n");
	}
	
	private static int solicitarOpcion() {
		int opcion;
		
		do {
			System.out.println("Seleccione una opcion: ");
			opcion = Integer.parseInt(teclado.nextLine());
		}while (opcion <1 || opcion > 6);
		
		return opcion;
	}
	
	private static char solicitarjarra() {
		char jarra;
		
		do {
			System.out.println("Elige la jarra (A/B): ");
			jarra = teclado.nextLine().toUpperCase().charAt(0);
		}while(jarra != 'A' && jarra!='B');
		
		return jarra;
	}

}