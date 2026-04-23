/*
 * 7. Realizar un programa que solicite un carácter por teclado e informe por pantalla si el carácter es una
vocal o no lo es. Si es una vocal mostrará el mensaje “Es la primera vocal (A)” o “Es la segunda vocal
(E)”, etc.
 */
package pack;
import java.util.Scanner;

public class Ej_7 {

	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		char caracter;
		
		System.out.print("Introduzca un carácter: ");

		caracter = teclado.nextLine().charAt(0);
		
		if (caracter == 'a' || caracter == 'A') {
			System.out.println("Es la primera vocal (A)");
		}
		else {
			if ( caracter == 'e' || caracter == 'E') {
				System.out.println("Es la segunda vocal (E)");
			}
			else {
				if (caracter == 'i' || caracter == 'I') {
					System.out.println("Es la tercera vocal (I)");
				}
				else {
					if (caracter == 'o' || caracter == 'O') {
						System.out.println("Es la cuarta vocal (O)");
					}
					else {
						if (caracter == 'u' || caracter == 'U') {
							System.out.println("Es la ultima vocal (U)");
						}
						else {
							System.out.println("No se ha introducido ninguna vocal");
						}
					}
				}
			}
		}
		
		
	}

}
