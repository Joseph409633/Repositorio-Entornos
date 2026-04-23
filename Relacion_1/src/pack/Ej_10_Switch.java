/*
 * 10. Realizar un programa que lea un carácter y dos números enteros por teclado. Si el carácter leído es un
	operador aritmético, calcular la operación correspondiente, si es cualquier otro debe mostrar un error.
 */
package pack;

import java.util.Scanner;

public class Ej_10_Switch {

	private static final char OPERADOR_DIVIDIR = '/';
	private static final char OPERADOR_MULTIPLICAR = '*';
	private static final char OPERADOR_RESTAR = '-';
	private static final char OPERADOR_SUMAR = '+';
	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		char operador;
		double numero1, numero2, total;
		
		System.out.print("Introduzca un operador (+, -, *, /): ");
		operador = teclado.nextLine().charAt(0);
		
		System.out.print("Introduzca el primer numero: ");
		numero1 = Double.parseDouble(teclado.nextLine());
		
		System.out.print("Introduzca el segundo numero: ");
		numero2 = Double.parseDouble(teclado.nextLine());
		
		
		switch(operador) {
		case OPERADOR_SUMAR:
			total = numero1+numero2;
			System.out.println(numero1+" + "+numero2 + " = " + total);
			break;
		case OPERADOR_RESTAR:
			total = numero1-numero2;
			System.out.println(numero1+" - "+numero2 + " = " + total);
			break;
		case OPERADOR_MULTIPLICAR:
			total = numero1*numero2;
			System.out.println(numero1+" * "+numero2 + " = " + total);
			break;
		case OPERADOR_DIVIDIR:
			if (numero2 != 0) {
				total = numero1/numero2;
				System.out.println(numero1+" / "+numero2 + " = " + total);		
			}			
			break;
		default:
			System.out.println("No se ha introducido un operador compatible.");
		}	
		
	}

}
