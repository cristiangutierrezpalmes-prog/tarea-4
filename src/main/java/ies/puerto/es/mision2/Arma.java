package ies.puerto.es.mision2;

import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Arma {
    private final String identificador;
    private final int danio;
    private int durabilidad;

    // TODO: Implementar y documentar.
    public Arma() {
        this.identificador = UUID.randomUUID().toString();
        this.danio = 20;
        this.durabilidad = 3;
    }



    // TODO: Implementar y documentar.
    public Arma(String identificador) {
        if (identificador== null || identificador.isBlank())
        this.identificador = identificador;
        this.danio = 3;
    }

    // TODO: Implementar y documentar.
    public Arma(String identificador, int danio, int durabilidad) {
        this.identificador = identificador;
        this.danio = danio;
        this.durabilidad = durabilidad;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public int getDanio() {
        return danio;
    }

    // TODO: Implementar y documentar.
    public int getDurabilidad() {
       return durabilidad;
    }

    // TODO: Implementar y documentar.
    public int atacar() {
        durabilidad -1;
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
