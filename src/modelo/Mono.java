package modelo;
import contratos.Caminante;
import contratos.Trepador;
public class Mono extends Mamifero implements Caminante,Trepador {

    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: uh uh ah ah");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Mono";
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
    public Mono copia() {
        Mono copia = new Mono(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}
