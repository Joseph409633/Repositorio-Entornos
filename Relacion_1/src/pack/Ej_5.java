/*
 * 5. Realizar un programa que solicite 4 números e imprima la media de los números. También debe
	imprimir aquellos números que son superiores a la media.
 */
package pack;
import java.util.Scanner;

public class Ej_5 {

	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		double numero1, numero2, numero3, numero4, media;

		System.out.print("Elija el primer número: ");
		numero1 = Double.parseDouble(teclado.nextLine());

		System.out.print("Elija el segundo número: ");
		numero2 = Double.parseDouble(teclado.nextLine());

		System.out.print("Elija el tercer número: ");
		numero3 = Double.parseDouble(teclado.nextLine());

		System.out.print("Elija el cuarto número: ");
		numero4 = Double.parseDouble(teclado.nextLine());

		media = (numero1 + numero2 + numero3 + numero4) / 4;

		System.out.println("La media de los cuatro numeros es: " + media);

		if (numero1 > media) {
			System.out.println("El numero " + numero1 + " es mayor a la media");
		}
		if (numero2 > media) {
			System.out.println("El numero " + numero2 + " es mayor a la media");
		}
		if (numero3 > media) {
			System.out.println("El numero " + numero3 + " es mayor a la media");
		}
		if (numero4 > media) {
			System.out.println("El numero " + numero4 + " es mayor a la media");
		}

	}

}
