package modelo;
import contratos.Nadador;

public class PezPayaso extends Pez implements Nadador{

    public PezPayaso(int id, String nombre, int edad, double peso, int energia,
                     String habitat, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, tipoAgua);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice : blub, blub");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pez payaso";
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)) {
            System.out.println(getNombre() + " esta nadando");
        }
    }

    @Override
    public PezPayaso copia() {
        PezPayaso copia = new PezPayaso(getId(), getNombre(), getEdad(), getPeso(),
                getEnergia(), getHabitat(), getTipoAgua());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}