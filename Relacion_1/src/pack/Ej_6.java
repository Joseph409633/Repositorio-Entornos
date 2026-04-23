
/*
 * 6. Un profesor usa una tabla de porcentajes para convertir calificaciones numéricas a letras. El programa
debe solicitar al usuario su calificación numérica y luego mostrar la letra correspondiente según esta
tabla:
	● A: 90 - 100
	● B: 80 - 89
	● C: 70 - 79
	● D: 60 - 69
	● F: 0 - 59
	Si la calificación ingresada no está en el rango 0-100, se debe mostrar un mensaje de error.
 */
package pack;
import java.util.Scanner;

public class Ej_6 {

	private static final int NOTA_B = 89;
	private static final int NOTA_C = 79;
	private static final int NOTA_D = 69;
	private static final int NOTA_F = 59;
	private static final int MAXIMA_NOTA = 100;
	
	private static Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {
		

		int notaAlumno;
		
		System.out.print("Introduzca la nota del alumno: ");
		notaAlumno = Integer.parseInt(teclado.nextLine());
		
		if (notaAlumno < 0 || notaAlumno > MAXIMA_NOTA) {
			System.out.println("La nota debe estar comprendida entre 0 y " + MAXIMA_NOTA);
		}
		else {
			if (notaAlumno <= NOTA_F) {
				System.out.println("Su nota es una F");
			}
			else {
				if (notaAlumno <= NOTA_D) {
					System.out.println("Su nota es una D");
				}
				else {
					if (notaAlumno <= NOTA_C) {
						System.out.println("Su nota es una C");
					}
					else {
						if (notaAlumno <= NOTA_B) {
							System.out.println("Su nota es una B");
						}
						else {
							System.out.println("Su nota es una  A");
						}
					}
				}
			}
		}
		
	}

}
