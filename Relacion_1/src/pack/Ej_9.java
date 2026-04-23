/*
 * Realizar un programa que lea por teclado dos marcaciones de un reloj digital (horas, minutos,
	segundos) comprendidas entre las 0:0:0 y las 23:59:59 e informe cual de ellas es mayor.
	◦ Ejemplo:
	▪ Hora 1: 12:35:37
	▪ Hora 2: 12:38:36
	▪ “Hora 2 es mayor”
 */
package pack;
import java.util.Scanner;

public class Ej_9 {

	
	private static Scanner teclado = new Scanner(System.in);
	public static void main(String[] args) {
		
		boolean datoIncorrecto = false;
		
		int horas1, minutos1, segundos1, total1;
		
		int horas2, minutos2, segundos2, total2;
		
		
		System.out.println("Primera hora");
		
		System.out.print("Introduzca la hora: ");
		horas1 = Integer.parseInt(teclado.nextLine());
		

		System.out.print("Introduzca los minutos: ");
		minutos1 = Integer.parseInt(teclado.nextLine());
		

		System.out.print("Introduzca los segundos: ");
		segundos1 = Integer.parseInt(teclado.nextLine());
		
		
		System.out.println("Segunda hora");
		
		System.out.print("Introduzca la hora: ");
		horas2 = Integer.parseInt(teclado.nextLine());
		

		System.out.print("Introduzca los minutos: ");
		minutos2 = Integer.parseInt(teclado.nextLine());
		

		System.out.println("Introduzca los segundos: ");
		segundos2 = Integer.parseInt(teclado.nextLine());
		
		if (horas1 < 0 || horas1 > 23 || minutos1 < 0 || minutos1 > 59 || segundos1 < 0 || segundos1 > 59) {
			System.out.println("La Primera hora es incorrecta");
			datoIncorrecto = true;
		}
		if (horas2 < 0 || horas2 > 23 || minutos2 < 0 || minutos2 > 59 || segundos2 < 0 || segundos2 > 59) {
			System.out.println("La Segunda hora es incorrecta");
			datoIncorrecto = true;
		}
		if (datoIncorrecto == true) {
			System.out.println("Alguna de las dos horas es incorrecta");
		}
		else {
			total2 = horas2*3600 + minutos2*60 + segundos2;
			total1 = horas1*3600 + minutos1*60 + segundos1;
			if (total1 > total2) {
				System.out.println("La hora 1 es mayor a la hora 2");
			}
			else {
				if (total1 < total2) {
					System.out.println("La hora 1 es menor a la hora 2");
				}
				else {
					System.out.println("Ambas horas son iguales");
				}
			}
		}
		
		
	}

}
