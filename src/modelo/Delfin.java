package modelo;
import contratos.Nadador;
import contratos.Buceador;

public class Delfin extends Mamifero implements Nadador, Buceador{
    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: Clic clic");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Delfin";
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
    public Delfin copia() {
        Delfin copia = new Delfin(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}
