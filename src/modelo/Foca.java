package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Foca extends Mamifero implements Nadador, Buceador{
    public Foca(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: Arf arf");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Foca";
    }
    @Override
    public void nadar() {
        if(consumirEnergia(10)){
            System.out.println(getNombre()+" esta nadando");
        }
    }
    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre()+" esta buceando");
        }
    }
    @Override
    public Foca copia() {
        Foca copia = new Foca(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}
