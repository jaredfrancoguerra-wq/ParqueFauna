package modelo;

public  abstract class Mamifero extends Animal {
   private String tipoPelaje;
   public Mamifero(int id, String nombre, int edad, double peso, int energia , String habitat , String tipoPelaje){
       super (id, nombre, edad, peso, energia, habitat);
       setTipoPelaje(tipoPelaje);
   }
   public String getTipoPelaje(){
       return tipoPelaje;
   }
   public void setTipoPelaje(String tipoPelaje){
       if (tipoPelaje == null || tipoPelaje.trim().isEmpty()){
           throw new IllegalArgumentException("el tipo de pelaje no puede estar vacio");
       }
       this.tipoPelaje = tipoPelaje;
   }
}
