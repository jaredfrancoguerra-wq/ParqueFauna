package modelo;

import contratos.Nadador;
import contratos.Buceador;

public class Pulpo extends Invertebrado implements Nadador, Buceador {

    public Pulpo(int id, String nombre, int edad, double peso, int energia,
                 String habitat, int numeroExtremidades) {
        super(id, nombre, edad, peso, energia, habitat, numeroExtremidades);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " no emite sonido: ...");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pulpo";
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
    public Pulpo copia() {
        Pulpo copia = new Pulpo(getId(), getNombre(), getEdad(), getPeso(),
                getEnergia(), getHabitat(), getNumeroExtremidades());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}