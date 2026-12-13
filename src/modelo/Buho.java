package modelo;

import contratos.Caminante;
import contratos.Volador;

public class Buho extends Ave implements Volador,Caminante {
    public Buho(int id, String nombre, int edad, double peso, int energia, String habitat , double envergaduraAlas ){
        super(id,nombre,edad,peso,energia,habitat,envergaduraAlas);
    }
    @Override
    public void emitirSonido(){
        System.out.println(getNombre() + " dice: UUU uuu");
    }
    @Override
    public String obtenerTipoAnimal(){
        return "Buho";
    }
    @Override
    public void volar() {
        if (consumirEnergia(15)) {
            System.out.println(getNombre() + " esta volando");
        }
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)) {
            System.out.println(getNombre() + " esta caminando");
        }
    }

    @Override
    public Buho copia() {
        Buho copia = new Buho(getId(), getNombre(), getEdad(), getPeso(),
                getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }

}
