package ies.puerto.es.mision2;

import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Guerrero {
    private final String identificador;
    private String nombre;
    private final Arma arma;

    // TODO: Implementar y documentar.
    public Guerrero() {
        this.identificador= UUID.randomUUID().toString();
        this.arma = new Arma();
        this.nombre= "Gato Azul";
    }

    // TODO: Implementar y documentar.
    public Guerrero(String identificador) {
        if (identificador== null || identificador.isBlank()){
            throw new IllegalArgumentException();
        }
        this.identificador = identificador(); {
            return identificador;
        }
    }

    // TODO: Implementar y documentar.
    public Guerrero(String identificador, String nombre, Arma arma) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public String getNombre() {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public Arma getArma() {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {

        }
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public int atacar() {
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
