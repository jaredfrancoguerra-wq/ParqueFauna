package modelo;

import contratos.Caminante;
import contratos.Buceador;
import contratos.Nadador;

public class Nutria extends Mamifero implements Nadador,Caminante,Buceador{
    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice : iiik iik ");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Nutria";
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre()+ "esta buceando");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre()+ " esta nadando");
        }
    }
    @Override
    public Nutria copia() {
        Nutria copia = new Nutria(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia();
    }
}
