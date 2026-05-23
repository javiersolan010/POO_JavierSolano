package main;

import java.io.Serializable;

public class PartidoPadel implements Serializable {

    private String pareja1;
    private String pareja2;
    private String marcadorFinal;

    public PartidoPadel(String pareja1, String pareja2, String marcadorFinal) {
        this.pareja1 = pareja1;
        this.pareja2 = pareja2;
        this.marcadorFinal = marcadorFinal;
    }

    public String getPareja1() {
        return pareja1;
    }

    public String getPareja2() {
        return pareja2;
    }

    public String getMarcadorFinal() {
        return marcadorFinal;
    }

    @Override
    public String toString() {
        return "Partido Padel:\n"
                + "Pareja 1: " + pareja1 + "\n"
                + "Pareja 2: " + pareja2 + "\n"
                + "Marcador: " + marcadorFinal;
    }
}
