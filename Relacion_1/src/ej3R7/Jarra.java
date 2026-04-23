/*
 * 3. Crear una clase Jarra que utilizaremos para simular algunas de las acciones que podemos realizar
con una jarra. Cada jarra tiene una determinada capacidad (en litros). Además una jarra dispondrá de
una cantidad de agua que podrá ir variando a medida que realicemos operaciones con ellas. Las jarras
se crearán siempre vacías.
Las acciones que podremos realizar sobre una jarra son:
◦ Llenar la jarra por completo desde un grifo.
◦ Vaciarla por completo.
◦ Volcar el contenido de una jarra en otra.
Por ejemplo: Disponemos de dos jarras A y B de capacidades 7 y 4 litros respectivamente. Podemos llenar
la jarra A (no podemos echar menos del total de la jarra porque no sabríamos a ciencia cierta cuánta agua
tendría). Luego volcar A sobre B (no cabe todo por lo que en A quedan 3 litros y B está llena). Ahora vaciar B.
Después volver a volcar A sobre B. En esta situación, A está vacía y B tiene 3 litros.
Además se debe guardar en la clase Jarra el total de agua que se ha consumido llenando objetos Jarra.
Realizar un programa que cree dos jarras A y B (solicitando las capacidades por teclado) inicialmente
vacías. Después se realizará un menú que permita:

1. Llenar jarra: Se solicitará con la pregunta “¿Qué jarra desea llenar (A/B)?” y se llenará la jarra
correspondiente.
2. Vaciar jarra: Se realizará la pregunta “¿Qué jarra desea vaciar (A/ B)?” y se vaciará la jarra
correspondiente.
3. Volcar jarra A en B .
4. Volcar jarra B en A.
5. Ver estado de las jarras: Se mostrará la capacidad y el agua que contiene, tanto para la
jarra A como para la B.
6. Salir: Cuando salga debe mostrarse un mensaje que indique "El total de agua que se ha
gastado llenando jarras es XXX litros".
 */

package ej3R7;

public class Jarra {

	private int numeroDeJarra;
	private double capacidad; // Litros
	private double cantidadAgua;
	private static double aguaConsumida = 0;
	
	private static int generadorNumerosJarra=0; // Debemos inicializarlo a 0
	
	public Jarra(double capacidad) throws JarraException{
		this.setCapacidad(capacidad);
		this.cantidadAgua = 0;
		this.numeroDeJarra = Jarra.generadorNumerosJarra + 1;
		Jarra.generadorNumerosJarra++;
	}
	
	private void setCapacidad(double capacidad) throws JarraException {
		if (capacidad <= 0) {
			throw new JarraException("La capacidad debe ser mayor a 0");
		}
		this.capacidad = capacidad;
	}
	
	private void setCantidadAgua(double cantidad) throws JarraException {
		
		if (cantidad > capacidad || cantidad < 0) {
			throw new JarraException("La cantidad de agua introducida es mayor a su capacidad");
		}
		
		this.cantidadAgua = cantidad;
		Jarra.aguaConsumida+=cantidad;
	}
	
	public static double getAguaConsumida() {
		return Jarra.aguaConsumida;
	}
	
	public static int getGeneradorNumerosJarra() {
		return Jarra.generadorNumerosJarra;
	}
	
	public double getCapacidad() {
		return this.capacidad;
	}
	
	public int getNumeroDeJarra() {
		return this.numeroDeJarra;
	}
	
	public double getCantidadAgua() {
		return this.cantidadAgua;
	}
	
	// Acciones
	public void llenarJarra() throws JarraException {
		this.setCantidadAgua(capacidad);
	}
	
	public void vaciarJarra() throws JarraException {
		this.setCantidadAgua(0);
	}
	
	public void volcarContenido(Jarra jarraB) throws JarraException {
		// A --> B
		// double cantidadAguaAux = 0;
		double cantidadALlenar;
		
		do {
			if (this.cantidadAgua == 0) {
				throw new JarraException("La jarra inicial esta vacía");
			}
			
			cantidadALlenar = jarraB.capacidad - jarraB.cantidadAgua;
			
			if (cantidadALlenar > this.cantidadAgua) {
				cantidadALlenar = this.cantidadAgua;
				jarraB.cantidadAgua += cantidadALlenar;
				this.cantidadAgua -= cantidadALlenar;
			}
			else {
				jarraB.cantidadAgua += cantidadALlenar;
				this.cantidadAgua -= cantidadALlenar;
			}
			
			Jarra.aguaConsumida += cantidadALlenar;
			
			if (jarraB.cantidadAgua == jarraB.capacidad) {
				jarraB.vaciarJarra();
			}
		}while (this.cantidadAgua > 0);
		
	}
	
	public String toString() {
		return "Capacidad jarra: " + this.capacidad + "\n"+
				"Cantidad agua: " + this.cantidadAgua + "\n"+
				"Numero de jarra: " + this.numeroDeJarra + "\n";
	}
	
}