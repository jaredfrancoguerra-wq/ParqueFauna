package modelo;
import contratos.Caminante;
public class TortugaTerrestre extends Reptil implements Caminante {
    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }
    @Override
    public void emitirSonido() {
        System.out.println( getNombre()+ " dice : ssss");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "TortugaTerrestre";
    }
    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+" esta caminando");
        }
    }
    @Override
    public TortugaTerrestre copia() {
        TortugaTerrestre copia = new TortugaTerrestre(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTemperaturaCorporal());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia();
    }
}
