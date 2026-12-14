package servicios;

import contratos.*;
import modelo.*;

import java.util.ArrayList;
import java.util.HashMap;

public class ParqueFauna {
    private ArrayList<Animal> animales = new ArrayList<>();
    private HashMap<Integer, Animal> animalesPorId = new HashMap<>();
    private ArrayList<Volador> voladores = new ArrayList<>();
    private ArrayList<Nadador> nadadores = new ArrayList<>();
    private ArrayList<Caminante> caminantes = new ArrayList<>();
    private ArrayList<Trepador> trepadores = new ArrayList<>();
    private ArrayList<Corredor> corredores = new ArrayList<>();
    private ArrayList<Buceador> buceadores = new ArrayList<>();

    // registar y clasificar
    public void registrar(Animal a) {
        if (animalesPorId.containsKey(a.getId())) {
            throw new IllegalArgumentException("ya existe un animal con el id " + a.getId());
        }
        animales.add(a);
        animalesPorId.put(a.getId(), a);
        clasificar(a);
    }
    private void clasificar(Animal a) {
        if (a instanceof Volador) voladores.add((Volador) a);
        if (a instanceof Nadador) nadadores.add((Nadador) a);
        if (a instanceof Caminante) caminantes.add((Caminante) a);
        if (a instanceof Trepador) trepadores.add((Trepador) a);
        if (a instanceof Corredor) corredores.add((Corredor) a);
        if (a instanceof Buceador) buceadores.add((Buceador) a);
    }
    private void desclasificar(Animal a) {
        if (a instanceof Volador) voladores.remove((Volador) a);
        if (a instanceof Nadador) nadadores.remove((Nadador) a);
        if (a instanceof Caminante) caminantes.remove((Caminante) a);
        if (a instanceof Trepador) trepadores.remove((Trepador) a);
        if (a instanceof Corredor) corredores.remove((Corredor) a);
        if (a instanceof Buceador) buceadores.remove((Buceador) a);
    }
    // buscar
    public boolean existeId(int id) {
        return animalesPorId.containsKey(id);
    }
    public Animal buscarPorId(int id) {
        return animalesPorId.get(id);
    }
    public ArrayList<Animal> buscarPorNombre(String nombre) {
        ArrayList<Animal> resultado = new ArrayList<>();
        for (Animal a : animales) {
            if (a.getNombre().equalsIgnoreCase(nombre.trim())) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    //eliminar y duplicar
    public boolean eliminar(int id) {
        Animal a = animalesPorId.remove(id);
        if (a == null) {
            return false;
        }
        animales.remove(a);
        desclasificar(a);
        return true;
    }
    private int siguienteId() {
        int max = 0;
        for (Animal a : animales) {
            if (a.getId() > max) {
                max = a.getId();
            }
        }
        return max + 1;
    }

    public Animal duplicar(int id) {
        Animal original = animalesPorId.get(id);
        if (original == null) {
            return null;
        }
        Animal copia = original.copia();
        copia.setId(siguienteId());
        registrar(copia);
        return copia;
    }

    // capacidad
    public static int contarCapacidades(Animal a) {
        int c = 0;
        if (a instanceof Volador) c++;
        if (a instanceof Nadador) c++;
        if (a instanceof Caminante) c++;
        if (a instanceof Trepador) c++;
        if (a instanceof Corredor) c++;
        if (a instanceof Buceador) c++;
        return c;
    }

    // estadistica
    public void mostrarEstadisticas() {
        if (animales.isEmpty()) {
            System.out.println("no hay animales registrados");
            return;
        }
        int mamiferos = 0, aves = 0, reptiles = 0, peces = 0, invertebrados = 0;
        int una = 0, dos = 0, tresOMas = 0;
        int energiaBaja = 0, totalAlimentaciones = 0;
        double sumaEdad = 0, sumaPeso = 0, sumaEnergia = 0;
        Animal mayorPeso = animales.get(0);
        Animal mayorEdad = animales.get(0);

        for (Animal a : animales) {
            if (a instanceof Mamifero) mamiferos++;
            else if (a instanceof Ave) aves++;
            else if (a instanceof Reptil) reptiles++;
            else if (a instanceof Pez) peces++;
            else if (a instanceof Invertebrado) invertebrados++;

            int c = contarCapacidades(a);
            if (c == 1) una++;
            else if (c == 2) dos++;
            else if (c >= 3) tresOMas++;

            sumaEdad += a.getEdad();
            sumaPeso += a.getPeso();
            sumaEnergia += a.getEnergia();
            totalAlimentaciones += a.getCantidadAlimentos();
            if (a.getEnergia() < 20) energiaBaja++;
            if (a.getPeso() > mayorPeso.getPeso()) mayorPeso = a;
            if (a.getEdad() > mayorEdad.getEdad()) mayorEdad = a;
        }

        int total = animales.size();
        System.out.println("----estadisticas----");
        System.out.println("total de animales: " + total);
        System.out.println("por tipo -> Mamiferos: " + mamiferos + ", Aves: " + aves
                + ", Reptiles: " + reptiles + ", Peces: " + peces
                + ", Invertebrados: " + invertebrados);
        System.out.println("por capacidad -> Voladores: " + voladores.size()
                + ", Nadadores: " + nadadores.size()
                + ", Caminantes: " + caminantes.size()
                + ", Trepadores: " + trepadores.size()
                + ", Corredores: " + corredores.size()
                + ", Buceadores: " + buceadores.size());
        System.out.println("Con una capacidad: " + una + ", con dos: " + dos
                + ", con tres o mas: " + tresOMas);
        System.out.printf("Promedio edad: %.2f, peso: %.2f, energia: %.2f%n",
                sumaEdad / total, sumaPeso / total, sumaEnergia / total);
        System.out.println("Mayor peso: " + mayorPeso.getNombre() + " (" + mayorPeso.getPeso() + ")");
        System.out.println("Mayor edad: " + mayorEdad.getNombre() + " (" + mayorEdad.getEdad() + ")");
        System.out.println("Animales con energia menor a 20: " + energiaBaja);
        System.out.println("Total de alimentaciones: " + totalAlimentaciones);
    }

    // get de  las collecciones

    public ArrayList<Animal> getAnimales() { return animales; }
    public ArrayList<Volador> getVoladores() { return voladores; }
    public ArrayList<Nadador> getNadadores() { return nadadores; }
    public ArrayList<Caminante> getCaminantes() { return caminantes; }
    public ArrayList<Trepador> getTrepadores() { return trepadores; }
    public ArrayList<Corredor> getCorredores() { return corredores; }
    public ArrayList<Buceador> getBuceadores() { return buceadores; }
}