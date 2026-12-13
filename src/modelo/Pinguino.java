package modelo;

import contratos.Nadador;
import contratos.Caminante;
import contratos.Buceador;

public class Pinguino extends Ave implements Nadador, Caminante, Buceador {

    public Pinguino(int id, String nombre, int edad, double peso, int energia,
                    String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: Honk honk");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pinguino";
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)) {
            System.out.println(getNombre() + " esta nadando");
        }
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)) {
            System.out.println(getNombre() + " esta caminando");
        }
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)) {
            System.out.println(getNombre() + " esta buceando");
        }
    }

    @Override
    public Pinguino copia() {
        Pinguino copia = new Pinguino(getId(), getNombre(), getEdad(), getPeso(),
                getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}