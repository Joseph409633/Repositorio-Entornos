/*
 * 11. Un parque de atracciones ofrece tarifas de entrada diferenciadas según la edad y la ocupación del
	visitante. Las tarifas son:
	● Niños menores de 12 años: Entrada gratuita.
	● Jóvenes entre 12 y 18 años: 50% de descuento.
	● Adultos mayores de 60 años: 25% de descuento.
	● Estudiantes (cualquier edad): 30% de descuento.
	● Profesores (cualquier edad): Entrada gratuita.
	El programa debe pedir la edad y la ocupación del visitante, y calcular el descuento correspondiente.
	Si el visitante no cumple con ninguno de estos casos, se debe mostrar que paga el precio completo.
	Los descuentos no son acumulables, y además debe diseñarse el programa para que se aplique el
	descuento más favorable a cada caso.
 */
package pack;
import java.util.Scanner;

public class Ej_11 {

	private static final int EDAD_MAXIMA = 100;
	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		int edad;
		
		char ocupacion;
		
		System.out.print("Introduzca su edad: ");
		edad = Integer.parseInt(teclado.nextLine());
		
		System.out.print("Introduzca su ocupacion Profesor(P) Estudiante(E): ");
		ocupacion = teclado.nextLine().charAt(0);
		
		if (edad < 0 || edad > EDAD_MAXIMA	) {
			System.out.println("La edad debe estar comprendida entre 0-100");
		}
		else {
			if (edad < 12 || ocupacion == 'P') { // EDAD_ENTRADA_GRATUITA
				System.out.println("Entrada gratuita");
			}
			else {
				if (edad < 18) { // EDAD_50_PORCIENTO
					System.out.println("Se le aplicará un 50% de descuento");
				}
				else {
					if (ocupacion == 'E') {
						System.out.println("Se le aplicará un 30% de descuento");
					}
					else {
						if (edad > 60) { // EDAD_25_PORCIENTO
							System.out.println("Se le aplicará un 25% de descuento");
						}
						else {
							System.out.println("No se le aplicará descuento");
						}
					}
				}
			}
		}

	}

}
