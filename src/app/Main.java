package app;

import modelo.Pato;

public class Main {
    public static void main(String[] args) {
        Pato p = new Pato(1, "Donald", 2, 3.5, 100, "Lago", 0.9);
        p.mostrarInformacion();
        p.volar();
        p.mostrarInformacion();
        p.emitirSonido();

        Pato c = p.copia();
        c.setId(2);
        c.setNombre("Daisy");
        p.mostrarInformacion();
        c.mostrarInformacion();
    }
}