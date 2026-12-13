package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Volador;

public class Ganso extends Ave implements Volador, Nadador, Caminante{
    public Ganso(int id, String  nombre , int edad, double peso, int energia, String habitat, double envergaduraAlas){
       super (id, nombre, edad,peso,energia,habitat,envergaduraAlas);
    }
    @Override
    public void emitirSonido(){
        System.out.println(getNombre()+ " dice : Onk onk");
    }
    @Override
    public String obtenerTipoAnimal(){
        return "Ganso";
    }
    @Override
    public void volar(){
      if(consumirEnergia(15)){
          System.out.println(getNombre()+ " esta volando");
      }
    }
    @Override
    public void nadar(){
        if (consumirEnergia(10)){
            System.out.println(getNombre()+ " esta nadando");
        }
    }
    @Override
    public void caminar(){
        if(consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }
    @Override
    public Ganso copia() {
        Ganso copia = new Ganso(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}


