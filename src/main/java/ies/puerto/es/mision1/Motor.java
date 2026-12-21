package ies.puerto.es.mision1;


import java.util.UUID;

/**
 * Clase de un kart
 * @author CristianGP
 * @version 1.0.0
 */

public class Motor {
    private final String identificador;
    private final int velocidadMaxima;
    private int velocidad;

    /**
     * Constructor por defecto de la clase
     */
    public Motor() {
        this.identificador = UUID.randomUUID().toString();
        this.velocidadMaxima = 80;
        this.velocidad = 0;
    }

    /**
     * Constructor de la clase con un identificador
     * @param identificador String valor unico del motor del kart
     */
    public Motor(String identificador) {
        this.identificador = identificador;
        this.velocidadMaxima = 80;
    }

    /**
     * Constructor de la clase con todos los parametros
     * @param identificador String valor unico del motor
     * @param velocidadMaxima int velocidad maxima del motor
     * @param velocidad velocidad actual del motor
     */
    public Motor(String identificador, int velocidadMaxima, int velocidad) {
        this.identificador = identificador;
        this.velocidadMaxima = velocidadMaxima;
        this.velocidad = velocidad;

    }

    /**
     * Getter del identificador
     * @return String
     */
    public String getIdentificador() {
        return this.identificador;
    }

    /**
     * Getter velocidad maxima
     * @return int
     */
    public int getVelocidadMaxima() {
        return this.velocidadMaxima;
    }

    /**
     * Getter velocidad
     * @return int
     */
    public int getVelocidad() {
        return velocidad;
    }

    /**
     * Funcion que incrementa la velocidad del motor
     * @param cantidad int valor en el que se incrementa la velocidad
     */
    public void acelerar(int cantidad) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Funcion que reduce la velocidad del motor
     * @param cantidad int valor en el que se decrementa la velocidad
     */
    public void frenar(int cantidad) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public boolean equals(Object otro) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public int hashCode() {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public String toString() {
        throw new UnsupportedOperationException("TODO");
    }
}