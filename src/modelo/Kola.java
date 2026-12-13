package modelo;
import contratos.Caminante;
import contratos.Trepador;

public class Kola extends Mamifero implements Caminante,Trepador {

    public Kola(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: bwaaah");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Koala";
    }
    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }
    @Override
    public void trepar() {
        if (consumirEnergia(12)){
            System.out.println(getNombre()+" est atrepando");
        }
    }

    @Override
    public Kola copia() {
        Kola copia = new Kola(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}
