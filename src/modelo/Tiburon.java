package modelo;

import contratos.Nadador;
import contratos.Buceador;

public class Tiburon extends Pez implements Nadador, Buceador {

    public Tiburon(int id, String nombre, int edad, double peso, int energia,
                   String habitat, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, tipoAgua);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " no emite sonido: ...");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Tiburon";
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)) {
            System.out.println(getNombre() + " esta nadando");
        }
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)) {
            System.out.println(getNombre() + " esta buceando");
        }
    }

    @Override
    public Tiburon copia() {
        Tiburon copia = new Tiburon(getId(), getNombre(), getEdad(), getPeso(),
                getEnergia(), getHabitat(), getTipoAgua());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}