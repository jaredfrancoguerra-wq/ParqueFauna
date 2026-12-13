package modelo;
import contratos.Caminante;
public class Elefante extends Mamifero implements Caminante{
    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice :Prrr");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Elefante";
    }
    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre()+" esta caminando");
        }
    }
    @Override
    public Elefante copia() {
        Elefante copia = new Elefante(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}
