/*
 * 3. Realizar un programa que lea un número por teclado. El programa debe imprimir en pantalla un
	mensaje con “El número xx es múltiplo de 2” o un mensaje con “El número xx es múltiplo de 3”. Si es
	múltiplo de 2 y de 3 deben aparecer los dos mensajes. Si no es múltiplo de ninguno de los dos el
	programa finaliza sin mostrar ningún mensaje.
 */
package pack;
import java.util.Scanner;

public class Ej_3 {

	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		int numeroIntroducido;
		
		System.out.print("Introduzca un número: ");
		numeroIntroducido = Integer.parseInt(teclado.nextLine());
		
		if(numeroIntroducido % 2 == 0) {
			System.out.println("El número " + numeroIntroducido +" es múltiplo de 2");
		}
		
		if (numeroIntroducido % 3 == 0) {
			System.out.println("El número " + numeroIntroducido +" es múltiplo de 3");
		}

	}

}
