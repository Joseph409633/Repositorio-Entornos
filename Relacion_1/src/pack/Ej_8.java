/*
 * 8. Realizar un programa que lea el estado civil de una persona (S-Soltero, C-Casado, V-Viudo y
	D-Divorciado) y su edad. Después debe mostrar por pantalla el porcentaje de retención que debe
	aplicarse de acuerdo con las siguientes reglas:
	◦ A los solteros o divorciados menores de 35 años, un 12%
	◦ Todas las personas mayores de 50 años, un 8.5%
	◦ A los viudos o casados menores de 35 años, un 11.3%
	◦ Al resto de casos se le aplica un 10.5%
 */

package pack;
import java.util.Scanner;

public class Ej_8 {

	private static final int EDAD_MAXIMA = 100;
	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		char estadoCivil;
		int edad;
		
		System.out.print("Introduce su estado civil (S-Soltero, C-Casado, V-Viudo D-Divorciado): ");
		estadoCivil = teclado.nextLine().charAt(0);
		
		System.out.print("Introduzca su edad: ");
		edad = Integer.parseInt(teclado.nextLine());
		
		if (edad < 0 || edad >= EDAD_MAXIMA) { // || estadoCivil != 'S' || estadoCivil != 'C' || estadoCivil != 'V' || estadoCivil != 'D'
			System.out.println("La edad introducida no es válida o el estado Civil no es válido");
		}
		else {
			if (edad < 35 && (estadoCivil == 'S' || estadoCivil == 'C' || estadoCivil == 'V' || estadoCivil == 'D')) {
				if (estadoCivil == 'S' || estadoCivil == 'D') {
					System.out.println("Se le aplica un 12%");
				}
				else {
					System.out.println("Se le aplica un 11.3%");
				}
			}
			else {
				if (edad > 50) {
					System.out.println("Se le aplica un 8.5%");
				}
				else {
					System.out.println("Se le aplica un 10.5%");
				}
			}
		}
		

	}

}
