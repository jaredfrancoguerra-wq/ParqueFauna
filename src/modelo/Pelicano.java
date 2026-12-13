package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Volador;

public class Pelicano extends Ave implements Volador, Nadador, Caminante{
    public Pelicano(int id, String  nombre , int edad, double peso, int energia, String habitat, double envergaduraAlas){
       super (id, nombre, edad,peso,energia,habitat,envergaduraAlas);
    }
    @Override
    public void emitirSonido(){
        System.out.println(getNombre()+ " dice : gruu gruu");
    }
    @Override
    public String obtenerTipoAnimal(){
        return "Pelicano";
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
    public Pelicano copia() {
        Pelicano copia = new Pelicano(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}


