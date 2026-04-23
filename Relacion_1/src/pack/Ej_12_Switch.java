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

public class Ej_12_Switch {
	
	private static final char TARTA_CHOCOLATE_NEGRO = 'N';
	private static final char TARTA_CHOCOLATE = 'C';
	private static final char TARTA_FRESA = 'F';
	private static final char TARTA_MANZANA = 'M';
	
	private static final double PRECIO_PERSONALIZACION = 2.75;
	private static final double PRECIO_NATA = 2.5;
	
	private static final int PRECIO_TARTA_CHOCOLATE_BLANCO = 15;
	private static final int PRECIO_TARTA_CHOCOLATE_NEGRO = 14;
	private static final int PRECIO_TARTA_MANZANA = 12;
	private static final int PRECIO_TARTA_FRESA = 16;
	
	
	
	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		char tipoTarta, anadirNata, personalizarTarta;
		double precioTarta = 0;
		
		System.out.println("De que tipo quiere la tarta? (M-Manzana, F-Fresa o C-Chocolate): ");
		
		tipoTarta = teclado.nextLine().charAt(0);
		
		switch(tipoTarta) {
			case TARTA_MANZANA:
				precioTarta = PRECIO_TARTA_MANZANA;
				break;
			case TARTA_FRESA:
				precioTarta = PRECIO_TARTA_FRESA;
				break;
			case TARTA_CHOCOLATE:
				char tipoTartaChocolate;
				
				System.out.println("Chocolate negro (N) o chocolate blanco (B): ");
				tipoTartaChocolate = teclado.nextLine().charAt(0);
				
				if (tipoTartaChocolate == TARTA_CHOCOLATE_NEGRO) {
					precioTarta = PRECIO_TARTA_CHOCOLATE_NEGRO;
				}
				else {
					precioTarta = PRECIO_TARTA_CHOCOLATE_BLANCO;
				}
				break;
			default:
				System.out.println("No se ha introducido ninguna tarta válida");
				break;
		}
		
		System.out.println("Desea añadir nata por 2.5€ (S/N): ");
		anadirNata = teclado.nextLine().charAt(0);
		
		if (anadirNata == 'S') {
			precioTarta = precioTarta + PRECIO_NATA;
		}
		
		System.out.println("Desea añadir personalización de nombre por 2.75€ (S/N): ");
		personalizarTarta = teclado.nextLine().charAt(0);
		
		if (personalizarTarta == 'S') {
			precioTarta = precioTarta + PRECIO_PERSONALIZACION;
		}
		
		System.out.println("El precio total de su tarta es: " + precioTarta);
		
	}

}