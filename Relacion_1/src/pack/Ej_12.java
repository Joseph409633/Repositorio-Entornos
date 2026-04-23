/*
 * 12. Una pastelería nos ha pedido realizar un programa que calcule el presupuesto de las tartas que
	fabrica.
	◦ El programa preguntará primero de qué tipo quiere la tarta (M- Manzana, F-Fresa o C-Chocolate).
	La tarta de manzana vale 12 euros y la de fresa 16. En caso de seleccionar la tarta de chocolate, el
	programa debe preguntar además si el chocolate es negro o blanco; la primera opción vale 14
	euros y la segunda 15.
	◦ Por último, en cualquiera de los tipos de tarta, se pregunta si se añade nata y si se personaliza con
	un nombre; la nata suma 2.50 y la escritura del nombre 2.75.
	◦ Para simplificar el ejercicio, puede suponerse que los datos de entrada son correctos, es decir, no
	debe validarse ningún dato de entrada.
 */
package pack;
import java.util.Scanner;

public class Ej_12 {
	
	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		char tipoTarta, anadirNata, personalizarTarta;
		double precioTarta;
		
		System.out.println("De que tipo quiere la tarta? (M-Manzana, F-Fresa o C-Chocolate): ");
		
		tipoTarta = teclado.nextLine().charAt(0);
		
		if (tipoTarta == 'M') {
			precioTarta = 12;
			//System.out.println("La tarta de manzana tiene un precio de " + precioTarta + " €");
		}
		else {
			if (tipoTarta == 'F') {
				precioTarta = 16;
				//System.out.println("La tarta de fresa tiene un precio de " + precioTarta + "€");
			}
			else {
				char tipoTartaChocolate;
				
				System.out.println("Chocolate negro (N) o chocolate blanco (B): ");
				tipoTartaChocolate = teclado.nextLine().charAt(0);
				
				if (tipoTartaChocolate == 'N') {
					precioTarta = 14;
				}
				else {
					precioTarta = 15;
				}
			}
		}
		
		System.out.println("Desea añadir nata por 2.5€ (S/N): ");
		anadirNata = teclado.nextLine().charAt(0);
		
		if (anadirNata == 'S') {
			precioTarta = precioTarta + 2.5;
		}
		
		System.out.println("Desea añadir personalización de nombre por 2.75€ (S/N): ");
		personalizarTarta = teclado.nextLine().charAt(0);
		
		if (personalizarTarta == 'S') {
			precioTarta = precioTarta + 2.75;
		}
		
		System.out.println("El precio total de su tarta es: " + precioTarta);
		
	}

}
