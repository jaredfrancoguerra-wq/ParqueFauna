package modelo;

import contratos.Caminante;
import contratos.Corredor;


public class Lobo extends Mamifero implements Caminante,Corredor{
    public Lobo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice : Auuu ");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Lobo";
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
    public Lobo copia() {
        Lobo copia = new Lobo(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia();
    }
}
