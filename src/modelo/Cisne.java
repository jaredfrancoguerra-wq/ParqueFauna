package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Volador;

public class Cisne extends Ave implements Volador, Nadador, Caminante{
    public Cisne(int id, String  nombre , int edad, double peso, int energia, String habitat, double envergaduraAlas){
       super (id, nombre, edad,peso,energia,habitat,envergaduraAlas);
    }
    @Override
    public void emitirSonido(){
        System.out.println(getNombre()+ " dice : tuuu tuuu");
    }
    @Override
    public String obtenerTipoAnimal(){
        return "Cisne";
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
    public Cisne copia() {
        Cisne copia = new Cisne(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}


