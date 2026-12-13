package modelo;
import contratos.Caminante;
import contratos.Corredor;
public class Avestruz extends Ave implements Caminante, Corredor{

    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + "dice : bum bum");

    }
    @Override
    public String obtenerTipoAnimal() {
        return "Avestruz ";
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println( getNombre()+"esta camindo");
        }
    }

    @Override
    public void correr() {
        if(consumirEnergia(20)){
            System.out.println(getNombre()+" esta corriendo");
        }

    }
    @Override
    public Animal copia() {
        Avestruz copia = new Avestruz(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getEnvergaduraAlas());
        copia.setCantidadAlimentos((getCantidadAlimentos()));
        return copia;
    }
}
