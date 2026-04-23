/*
 * 2. Realizar un programa que solicite las longitudes de tres lados de un triángulo. Debe informar de si el
	triángulo es:
		● Equilátero: si los tres lados son iguales.
		● Isósceles: si dos lados son iguales.
		● Escaleno: si todos los lados son diferentes.
 */
package pack;
import java.util.Scanner;


public class Ej_2 {
	
	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		double lado1, lado2, lado3;
		
		System.out.print("Introduzca el primer lado: ");
		lado1 = Double.parseDouble(teclado.nextLine());
		
		System.out.print("Introduzca el segundo lado: ");
		lado2 = Double.parseDouble(teclado.nextLine());
		
		System.out.print("Introduzca el tercer lado: ");
		lado3 = Double.parseDouble(teclado.nextLine());
		
		if (lado1 < 0 || lado2 < 0 || lado3 < 0)
		{
			System.out.println("Los lados no pueden ser negativos");
		}
		else {
			if (lado1 == lado2 && lado2 == lado3) {
				System.out.println("Es un triángulo equilatero");
			}
			else {
				if (lado1 != lado2 && lado2 != lado3) {
					System.out.println("Es un triángulo escaleno");
				}
				else {
					System.out.println("Es un triángulo isósceles");
				}
			}
		}
	}
}
