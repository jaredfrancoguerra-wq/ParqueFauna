package modelo;
import contratos.Volador;
import contratos.Nadador;
import contratos.Caminante;

public class Pato extends Ave implements Volador, Nadador, Caminante{
    public Pato(int id, String  nombre ,int edad, double peso, int energia, String habitat, double envergaduraAlas){
       super (id, nombre, edad,peso,energia,habitat,envergaduraAlas);
    }
    @Override
    public void emitirSonido(){
        System.out.println(getNombre()+ " dice : cuac cuac");
    }
    @Override
    public String obtenerTipoAnimal(){
        return "Pato";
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
    public Pato copia() {
        Pato copia = new Pato(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }
}


