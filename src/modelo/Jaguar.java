package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;

public class Jaguar extends Mamifero implements Nadador,Caminante,Corredor,Trepador{
    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice : grrr ");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Jaguar";
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }

    @Override
    public void correr() {
        if (consumirEnergia(20)){
            System.out.println(getNombre()+ "esta corriendo");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre()+ " esta nadando");
        }
    }
    @Override
    public void trepar() {
        if (consumirEnergia(12)) {
            System.out.println(getNombre() + " esta trepando");
        }
    }
    @Override
    public Jaguar copia() {
        Jaguar copia = new Jaguar(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia();
    }
}
