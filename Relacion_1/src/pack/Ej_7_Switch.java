/*
 * 7. Realizar un programa que solicite un carácter por teclado e informe por pantalla si el carácter es una
vocal o no lo es. Si es una vocal mostrará el mensaje “Es la primera vocal (A)” o “Es la segunda vocal
(E)”, etc.
 */
package pack;
import java.util.Scanner;

public class Ej_7_Switch {

	private static final char VOCAL_U = 'u';
	private static final char VOCAL_O = 'o';
	private static final char VOCAL_I = 'i';
	private static final char VOCAL_E = 'e';
	private static final char VOCAL_A = 'a';
	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		char caracter;
		
		System.out.print("Introduzca un carácter: ");

		caracter = teclado.nextLine().charAt(0);
		
		switch(caracter) {
			case VOCAL_A:
				System.out.println("Es la primera vocal A");
				break;
			case VOCAL_E:
				System.out.println("Es la segunda vocal E");
				break;
			case VOCAL_I:
				System.out.println("Es la tercera vocal I");
				break;
			case VOCAL_O:
				System.out.println("Es la cuarta vocal O");
				break;
			case VOCAL_U:
				System.out.println("Es la quinta vocal U");
				break;
			default:
				System.out.println("No se ha introducido ninguna vocal");
				break;
		}
			
		
		
	}

}
