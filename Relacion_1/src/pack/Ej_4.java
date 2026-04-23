/*
 * 4. Realizar un programa que lea la edad de una persona menor a 100 años e informe de si es un niño
	(0-12 años), un adolescente (13-17), un joven (18-29) o un adulto.
 */

// Falta crear constantes.
package pack;
import java.util.Scanner;

public class Ej_4 {

	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		int edadUsuario;

		System.out.print("Introduzca su edad: ");
		edadUsuario = Integer.parseInt(teclado.nextLine());

		if (edadUsuario < 0 || edadUsuario >= 100) {
			System.out.println("La edad debe estar comprendida entre 0 - 100 años");
		} else {
			if (edadUsuario <= 12) {
				System.out.println("El usuario es un niño");
			} else {
				if (edadUsuario <= 17) {
					System.out.println("El usuario es un adolescente");
				} else {
					if (edadUsuario <= 29) {
						System.out.println("El usuario es un joven");
					} else {
						System.out.println("El usuario es un adulto");
					}
				}
			}
		}

	}

}
