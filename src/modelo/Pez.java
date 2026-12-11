package modelo;

public  abstract class Pez extends Animal{
    private String tipoAgua;
    public Pez(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoAgua){
        super(id, nombre, edad,peso,energia,habitat);
        setTipoAgua(tipoAgua);
    }
    public String getTipoAgua(){
        return tipoAgua;
    }
    public void setTipoAgua(String tipoAgua){
        if(tipoAgua == null || tipoAgua.trim().isEmpty()){
            throw new IllegalArgumentException("el tipo agua no puede quedar vacio");
        }
        this.tipoAgua=tipoAgua;
    }
}
