package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Orca extends Mamifero implements Nadador, Buceador{
    public Orca(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: Iiiih");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Orca";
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
    public Orca copia() {
        Orca copia = new Orca(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}
