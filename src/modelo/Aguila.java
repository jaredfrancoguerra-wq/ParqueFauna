package modelo;
import contratos.Volador;
import contratos.Caminante;
public class Aguila extends Ave implements Volador,Caminante {
    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat , double envergaduraAlas ){
        super(id,nombre,edad,peso,energia,habitat,envergaduraAlas);
    }
    @Override
    public void emitirSonido(){
        System.out.println(getNombre() + " dice: Kiii kiii");
    }
    @Override
    public String obtenerTipoAnimal(){
        return "Aguila";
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
    public Aguila copia() {
        Aguila copia = new Aguila(getId(), getNombre(), getEdad(), getPeso(),
                getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }

}
