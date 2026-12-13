package modelo;
 import contratos.Volador;
public class Murcielago extends Mamifero implements Volador {
    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+"dice : iiii iii ");
    }
    @Override
    public String obtenerTipoAnimal() {
        return "Murcielago";
    }
    @Override
    public void volar() {
        if (consumirEnergia(15)){
            System.out.println(getNombre()+" esta volando");
        }
    }
    @Override
    public Murcielago copia() {
        Murcielago copia = new Murcielago(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}
