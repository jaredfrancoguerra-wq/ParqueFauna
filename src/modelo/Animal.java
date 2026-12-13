package modelo;

public abstract class Animal {
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    public Animal (int id, String nombre, int edad, double peso, int energia, String habitat){
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
        this.cantidadAlimentos = 0;
    }
    public int getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }
    public double getPeso(){
        return peso;
    }

    public int getEnergia(){
        return energia;
    }
    public String getHabitat(){
        return habitat;
    }
    public int getCantidadAlimentos(){
        return cantidadAlimentos;
    }
    // setters con validacion
    public void setId (int id){
        if (id <=0){
            throw new IllegalArgumentException("El id debe ser positivo");
        }
        // si el dato es invalido se lanza una exepcion con thown new IllegalArgumentException. el programa rechaza e dato y no lo gyarda
        this.id = id;
        // si pasa la validacion se guarda con this.id = id;
    }
    public void setNombre(String nombre){
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("el nombre no puede estar vacio");

        }
        this.nombre = nombre;
    }
    public void setEdad(int edad){
        if ( edad <0 ){
            throw new IllegalArgumentException("la edad no puede ser negativa");
        }
        this.edad = edad;
    }
    public void setPeso( double peso){
        if (peso <= 0){
            throw new IllegalArgumentException("el peso debe ser mayor a 0");
        }
        this.peso= peso;
    }
    public void setEnergia(int energia){
        if(energia < 0 || energia > 100){
            throw new IllegalArgumentException("la energia debe estar entre 0 y 100");
        }
        this.energia=energia;
    }
    public void setHabitat( String habitat){
        if( habitat == null || habitat.trim().isEmpty()){
            throw new IllegalArgumentException(" el habitat no puede estar vacio");
        }
        this.habitat = habitat;
    }
    public void setCantidadAlimentos ( int cantidadAlimentos){
        if(cantidadAlimentos < 0){
            throw new IllegalArgumentException("la cantidad de alimentos no puede ser negativo");
        }
        this.cantidadAlimentos= cantidadAlimentos;
    }
    // metodos abstractos- cada animal los escribe a su manera
    public abstract void emitirSonido();
    public abstract String obtenerTipoAnimal();
    public abstract Animal copia();
     // alimentar ( sobrecarga)
    public void alimentar (){
        setEnergia(Math.min(100, energia + 20 ));
        cantidadAlimentos++;
    }
    public void alimentar ( int cantidad){
        if(cantidad <= 0 ){
            throw new IllegalAccessError(" la cantidad debe ser mayor a 0");
        }
        setEnergia(Math.min(100, energia +( cantidad * 5 )));
    }
    // descansar ( sobrecarga)
    public void descanzar (){
        setEnergia(Math.min(100 ,energia +10));
    }
    public void descansar (int minutos){
        if( minutos <=0){
            throw new IllegalArgumentException("los minutos deben ser mayores que 0");
        }
        setEnergia(Math.min(100, energia+ minutos));
    }
    // ayudante para las actividades
    protected boolean consumirEnergia(int costo){
        if (energia>= costo){
            energia = energia -costo ;
            return true;
        }
        System.out.println("energia insuficiente");
        return false;
    }
    //mostrar
    public void mostrarInformacion(){
        System.out.println("ID: " +id+ "nombre: " + nombre+ "tipo: " + obtenerTipoAnimal()+ "edad: "+ edad+ "peso: "+ peso+ "energia: " +energia+ " habitat: "+habitat+ "alimentacion: " +cantidadAlimentos);
    }



}
