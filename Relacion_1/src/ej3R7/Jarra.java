package ej3R7;

/**
 * Representa una jarra con capacidad definida en litros y cantidad de agua que contiene.
 * Se puede llenar, vaciar y volcar el contenido de una jarra en otra.
 * Además, guarda el total de agua consumida al llenar jarras.
 */
public class Jarra {

    /**
     * Número único que identifica la jarra. Se asigna de manera secuencial a medida que se crean las jarras.
     */
    private int numeroDeJarra;

    /**
     * Capacidad de la jarra en litros.
     */
    private double capacidad;

    /**
     * Cantidad de agua que contiene la jarra en litros.
     */
    private double cantidadAgua;

    /**
     * Total de agua consumida al llenar jarras.
     * Este valor es acumulado estáticamente para todas las jarras.
     */
    private static double aguaConsumida = 0;

    /**
     * Generador de números únicos para las jarras. Asegura que cada jarra tenga un número único.
     */
    private static int generadorNumerosJarra = 0;

    /**
     * Constructor de la clase Jarra.
     * Crea una jarra vacía con la capacidad especificada.
     * 
     * @param capacidad Capacidad de la jarra en litros.
     * @throws JarraException Si la capacidad es menor o igual a cero.
     */
    public Jarra(double capacidad) throws JarraException {
        this.setCapacidad(capacidad);
        this.cantidadAgua = 0;
        this.numeroDeJarra = Jarra.generadorNumerosJarra + 1;
        Jarra.generadorNumerosJarra++;
    }

    /**
     * Establece la capacidad de la jarra.
     * 
     * @param capacidad La capacidad en litros de la jarra.
     * @throws JarraException Si la capacidad es menor o igual a cero.
     */
    private void setCapacidad(double capacidad) throws JarraException {
        if (capacidad <= 0) {
            throw new JarraException("La capacidad debe ser mayor a 0");
        }
        this.capacidad = capacidad;
    }

    /**
     * Establece la cantidad de agua en la jarra.
     * 
     * @param cantidad Cantidad de agua en litros.
     * @throws JarraException Si la cantidad de agua es mayor que la capacidad de la jarra o menor a cero.
     */
    private void setCantidadAgua(double cantidad) throws JarraException {
        if (cantidad > capacidad || cantidad < 0) {
            throw new JarraException("La cantidad de agua introducida es mayor a su capacidad");
        }
        this.cantidadAgua = cantidad;
        Jarra.aguaConsumida += cantidad;
    }

    /**
     * Obtiene el total de agua consumida al llenar jarras.
     * 
     * @return El total de agua consumida.
     */
    public static double getAguaConsumida() {
        return Jarra.aguaConsumida;
    }

    /**
     * Obtiene el número de jarras creadas hasta el momento.
     * 
     * @return El número de jarras creadas.
     */
    public static int getGeneradorNumerosJarra() {
        return Jarra.generadorNumerosJarra;
    }

    /**
     * Obtiene la capacidad de la jarra en litros.
     * 
     * @return La capacidad de la jarra.
     */
    public double getCapacidad() {
        return this.capacidad;
    }

    /**
     * Obtiene el número de la jarra.
     * 
     * @return El número de la jarra.
     */
    public int getNumeroDeJarra() {
        return this.numeroDeJarra;
    }

    /**
     * Obtiene la cantidad de agua que contiene la jarra.
     * 
     * @return La cantidad de agua en la jarra.
     */
    public double getCantidadAgua() {
        return this.cantidadAgua;
    }

    // --------------------- Acciones ---------------------

    /**
     * Llena la jarra completamente con agua hasta su capacidad máxima.
     * 
     * @throws JarraException Si la jarra ya tiene más agua que su capacidad.
     */
    public void llenarJarra() throws JarraException {
        this.setCantidadAgua(capacidad);
    }

    /**
     * Vacía completamente la jarra, dejando la cantidad de agua en 0.
     * 
     * @throws JarraException Si la jarra no se puede vaciar correctamente.
     */
    public void vaciarJarra() throws JarraException {
        this.setCantidadAgua(0);
    }

    /**
     * Vuelca el contenido de la jarra actual (A) en otra jarra (B).
     * Si la jarra B se llena, vacía el contenido de la jarra B para seguir volcando el agua.
     * 
     * @param jarraB La jarra en la que volcar el contenido.
     * @throws JarraException Si la jarra inicial está vacía o hay algún problema al volcar el agua.
     */
    public void volcarContenido(Jarra jarraB) throws JarraException {
        // A --> B
        double cantidadALlenar;

        do {
            if (this.cantidadAgua == 0) {
                throw new JarraException("La jarra inicial está vacía");
            }

            cantidadALlenar = jarraB.capacidad - jarraB.cantidadAgua;

            if (cantidadALlenar > this.cantidadAgua) {
                cantidadALlenar = this.cantidadAgua;
                jarraB.cantidadAgua += cantidadALlenar;
                this.cantidadAgua -= cantidadALlenar;
            } else {
                jarraB.cantidadAgua += cantidadALlenar;
                this.cantidadAgua -= cantidadALlenar;
            }

            Jarra.aguaConsumida += cantidadALlenar;

            // Si jarraB se llena, la vaciamos
            if (jarraB.cantidadAgua == jarraB.capacidad) {
                jarraB.vaciarJarra();
            }
        } while (this.cantidadAgua > 0);
    }

    /**
     * Devuelve una representación en cadena del estado de la jarra.
     * 
     * @return Una cadena que muestra la capacidad, la cantidad de agua y el número de la jarra.
     */
    public String toString() {
        return "Capacidad jarra: " + this.capacidad + "\n" +
               "Cantidad agua: " + this.cantidadAgua + "\n" +
               "Número de jarra: " + this.numeroDeJarra + "\n";
    }
}