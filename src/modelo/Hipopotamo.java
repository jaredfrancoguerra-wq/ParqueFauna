package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Hipopotamo extends Mamifero implements Nadador,Caminante{
    public Hipopotamo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice : groaar");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Hipopotamo";
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre()+ " esta nadando");
        }
    }
    @Override
    public Hipopotamo copia() {
        Hipopotamo copia = new Hipopotamo(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia();
    }
}
