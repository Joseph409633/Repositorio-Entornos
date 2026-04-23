/*
 * 10. Realizar un programa que lea un carácter y dos números enteros por teclado. Si el carácter leído es un
	operador aritmético, calcular la operación correspondiente, si es cualquier otro debe mostrar un error.
 */
package pack;
import java.util.Scanner;

public class Ej_10 {

	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		char operador;
		double numero1, numero2, total;
		
		System.out.print("Introduzca un operador: ");
		operador = teclado.nextLine().charAt(0);
		
		if (operador != '+' && operador != '-' && operador != '*' && operador != '/') {
			System.out.println("Operador inválido");
		}
		else {
			
			System.out.print("Introduzca el primer numero: ");
			numero1 = Double.parseDouble(teclado.nextLine());
			
			System.out.print("Introduzca el segundo numero: ");
			numero2 = Double.parseDouble(teclado.nextLine());
			
			if (operador == '+') {
				
				total = numero1+numero2;
				System.out.println(numero1+" + "+numero2 + " = " + total);
			}
			else {
				if (operador == '-') {
					
					total = numero1-numero2;
					System.out.println(numero1+" - "+numero2 + " = " + total);
				}
				else {
					if (operador == '*') {
						
						total = numero1*numero2;
						System.out.println(numero1+" * "+numero2 + " = " + total);					
					}
					else {
						if (numero2 != 0) {
							total = numero1/numero2;
							System.out.println(numero1+" / "+numero2 + " = " + total);		
						}			
					}
				}
			}
		}		
		
	}

}
