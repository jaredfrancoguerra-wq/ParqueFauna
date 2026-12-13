package modelo;
import contratos.Caminante;
import contratos.Nadador;

public class Cocodrilo extends Reptil implements Caminante, Nadador {
    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }
    @Override
    public void emitirSonido() {
        System.out.println( getNombre()+ " dice : grrr");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Cocodrilo";
    }
    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+" esta caminando");
        }
    }
    @Override
    public void nadar() {
        if (consumirEnergia(10)) {
            System.out.println(getNombre() + " esta nadando");
        }
    }
    @Override
    public Cocodrilo copia() {
        Cocodrilo copia = new Cocodrilo(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTemperaturaCorporal());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia();
    }
}
