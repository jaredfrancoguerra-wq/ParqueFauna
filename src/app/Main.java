package app;

import contratos.*;
import modelo.*;
import servicios.ParqueFauna;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ParqueFauna parque = new ParqueFauna();

    private static final String[] NOMBRES = {
            "Pato", "Aguila", "Pinguino", "Tortuga terrestre", "Delfin", "Ganso",
            "Cisne", "Foca", "Elefante", "Murcielago", "Avestruz", "Tiburon",
            "Cocodrilo", "Hipopotamo", "Flamenco", "Perro", "Orca", "Pelicano",
            "Buho", "Lobo", "Pez payaso", "Mono", "Jaguar", "Guepardo", "Koala",
            "Nutria", "Pulpo"
    };

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            switch (opcion) {
                case 1: registrarAnimal(); break;
                case 2: mostrarTodos(); break;
                case 3: buscarPorId(); break;
                case 4: buscarPorNombre(); break;
                case 5: modificarAnimal(); break;
                case 6: eliminarAnimal(); break;
                case 7: escucharSonidos(); break;
                case 8: clasificarPorTipo(); break;
                case 9: clasificarPorCapacidad(); break;
                case 10: ejecutarActividad(); break;
                case 11: alimentarAnimal(); break;
                case 12: descansarAnimal(); break;
                case 13: duplicarAnimal(); break;
                case 14: mostrarVariasCapacidades(); break;
                case 15: parque.mostrarEstadisticas(); break;
                case 0: System.out.println("Hasta pronto"); break;
                default: System.out.println("Opcion invalida");
            }
        } while (opcion != 0);
    }

    // creamos el menu
    private static void mostrarMenu() {
        System.out.println();
        System.out.println("Parque fauna------");
        System.out.println("1. registrar animal");
        System.out.println("2. mostrar todos los animales");
        System.out.println("3. buscar animal por ID");
        System.out.println("4. buscar animal por nombre");
        System.out.println("5. modificar informacion de un animal");
        System.out.println("6. eliminar animal");
        System.out.println("7. escuchar sonidos");
        System.out.println("8. clasificar animales por tipo");
        System.out.println("9. clasificar animales por capacidad");
        System.out.println("10. ejecutar actividad de un animal");
        System.out.println("11. alientar animal");
        System.out.println("12. permitir descansar a un animal");
        System.out.println("13. duplicar animal");
        System.out.println("14. mostrar animales con varias capacidades");
        System.out.println("15. mostrar estadisticas");
        System.out.println("0. salir");
    }

    //leer datos
    private static int leerOpcion() {
        System.out.print("Selecione una opcion: ");
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(" ingresar un numero entero");
            }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("ingresar un numero");
            }
        }
    }

    private static Animal pedirAnimal() {
        int id = leerEntero("ID del animal: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("no existe un animal con ese ID");
        }
        return a;
    }

    // registramos
    private static void registrarAnimal() {
        System.out.println("--- Tipos de animal ---");
        for (int i = 0; i < NOMBRES.length; i++) {
            System.out.println((i + 1) + ". " + NOMBRES[i]);
        }
        int tipo = leerEntero("Tipo (1-27): ");
        if (tipo < 1 || tipo > 27) {
            System.out.println("Tipo invalido");
            return;
        }
        int id = leerEntero("ID: ");
        if (parque.existeId(id)) {
            System.out.println("Rechazado: ya existe un animal con ese ID");
            return;
        }
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            int edad = leerEntero("Edad: ");
            double peso = leerDecimal("Peso (kg): ");
            int energia = leerEntero("Energia (0-100): ");
            System.out.print("Habitat: ");
            String habitat = sc.nextLine();
            Animal a = crearAnimal(tipo, id, nombre, edad, peso, energia, habitat);
            parque.registrar(a);
            System.out.println("Registro exitoso");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }

    private static Animal crearAnimal(int tipo, int id, String n, int e, double p,
                                      int en, String h) {
        double envergadura = 0, temperatura = 0;
        String pelaje = "", agua = "";
        int extremidades = 0;

        switch (tipo) {
            case 1: case 2: case 3: case 6: case 7: case 11: case 15: case 18: case 19:
                envergadura = leerDecimal("Envergadura de alas (m): ");
                break;
            case 4: case 13:
                temperatura = leerDecimal("Temperatura corporal (C): ");
                break;
            case 12: case 21:
                System.out.print("Tipo de agua (dulce/salada): ");
                agua = sc.nextLine();
                break;
            case 27:
                extremidades = leerEntero("Numero de extremidades: ");
                break;
            default:
                System.out.print("Tipo de pelaje: ");
                pelaje = sc.nextLine();
        }

        switch (tipo) {
            case 1: return new Pato(id, n, e, p, en, h, envergadura);
            case 2: return new Aguila(id, n, e, p, en, h, envergadura);
            case 3: return new Pinguino(id, n, e, p, en, h, envergadura);
            case 4: return new TortugaTerrestre(id, n, e, p, en, h, temperatura);
            case 5: return new Delfin(id, n, e, p, en, h, pelaje);
            case 6: return new Ganso(id, n, e, p, en, h, envergadura);
            case 7: return new Cisne(id, n, e, p, en, h, envergadura);
            case 8: return new Foca(id, n, e, p, en, h, pelaje);
            case 9: return new Elefante(id, n, e, p, en, h, pelaje);
            case 10: return new Murcielago(id, n, e, p, en, h, pelaje);
            case 11: return new Avestruz(id, n, e, p, en, h, envergadura);
            case 12: return new Tiburon(id, n, e, p, en, h, agua);
            case 13: return new Cocodrilo(id, n, e, p, en, h, temperatura);
            case 14: return new Hipopotamo(id, n, e, p, en, h, pelaje);
            case 15: return new Flamenco(id, n, e, p, en, h, envergadura);
            case 16: return new Perro(id, n, e, p, en, h, pelaje);
            case 17: return new Orca(id, n, e, p, en, h, pelaje);
            case 18: return new Pelicano(id, n, e, p, en, h, envergadura);
            case 19: return new Buho(id, n, e, p, en, h, envergadura);
            case 20: return new Lobo(id, n, e, p, en, h, pelaje);
            case 21: return new PezPayaso(id, n, e, p, en, h, agua);
            case 22: return new Mono(id, n, e, p, en, h, pelaje);
            case 23: return new Jaguar(id, n, e, p, en, h, pelaje);
            case 24: return new Guepardo(id, n, e, p, en, h, pelaje);
            case 25: return new Koala(id, n, e, p, en, h, pelaje);
            case 26: return new Nutria(id, n, e, p, en, h, pelaje);
            default: return new Pulpo(id, n, e, p, en, h, extremidades);
        }
    }

    // mostramos y buscamos
    private static void mostrarTodos() {
        ArrayList<Animal> lista = parque.getAnimales();
        if (lista.isEmpty()) {
            System.out.println("no hay animales registrados");
            return;
        }
        for (Animal a : lista) {
            a.mostrarInformacion();
        }
    }

    private static void buscarPorId() {
        int id = leerEntero("ID a buscar: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("no existe un animal con ese ID");
        } else {
            a.mostrarInformacion();
        }
    }

    private static void buscarPorNombre() {
        System.out.print("nombre a buscar: ");
        String nombre = sc.nextLine();
        ArrayList<Animal> resultado = parque.buscarPorNombre(nombre);
        if (resultado.isEmpty()) {
            System.out.println("no se encontraron animales con ese nombre");
        } else {
            for (Animal a : resultado) {
                a.mostrarInformacion();
            }
        }
    }

    // se modifica
    private static void modificarAnimal() {
        Animal a = pedirAnimal();
        if (a == null) return;
        System.out.println("1. Nombre  2. Edad  3. Peso  4. Energia  5. Habitat");
        int op = leerEntero("que se desea modificar: ");
        try {
            switch (op) {
                case 1:
                    System.out.print("nuevo nombre: ");
                    a.setNombre(sc.nextLine());
                    break;
                case 2: a.setEdad(leerEntero("nueva edad: ")); break;
                case 3: a.setPeso(leerDecimal("nuvo peso: ")); break;
                case 4: a.setEnergia(leerEntero("nueva energia: ")); break;
                case 5:
                    System.out.print("nuevo habitat: ");
                    a.setHabitat(sc.nextLine());
                    break;
                default:
                    System.out.println("opcion invalida");
                    return;
            }
            System.out.println("informacion se modifico");
        } catch (IllegalArgumentException e) {
            System.out.println("rechazado: " + e.getMessage());
        }
    }

    // eliminar
    private static void eliminarAnimal() {
        int id = leerEntero("ID del animal a eliminar: ");
        if (parque.eliminar(id)) {
            System.out.println("animal eliminado");
        } else {
            System.out.println("no existe un animal con ese ID");
        }
    }

    // sonido
    private static void escucharSonidos() {
        if (parque.getAnimales().isEmpty()) {
            System.out.println("No hay animales registrados");
            return;
        }
        for (Animal a : parque.getAnimales()) {
            a.emitirSonido();
        }
    }

    // clasificamos por tipo
    private static void clasificarPorTipo() {
        mostrarPorClase("Mamiferos", Mamifero.class);
        mostrarPorClase("Aves", Ave.class);
        mostrarPorClase("Reptiles", Reptil.class);
        mostrarPorClase("Peces", Pez.class);
        mostrarPorClase("Invertebrados", Invertebrado.class);
    }

    private static void mostrarPorClase(String titulo, Class<?> clase) {
        System.out.println("--- " + titulo + " ---");
        for (Animal a : parque.getAnimales()) {
            if (clase.isInstance(a)) {
                a.mostrarInformacion();
            }
        }
    }

    // clasificamos por capacidad
    private static void clasificarPorCapacidad() {
        int op;
        do {
            System.out.println("1. Voladores  2. Nadadores  3. Caminantes");
            System.out.println("4. Trepadores  5. Corredores  6. Buceadores  0. Volver");
            op = leerOpcion();
            switch (op) {
                case 1: mostrarLista(parque.getVoladores()); break;
                case 2: mostrarLista(parque.getNadadores()); break;
                case 3: mostrarLista(parque.getCaminantes()); break;
                case 4: mostrarLista(parque.getTrepadores()); break;
                case 5: mostrarLista(parque.getCorredores()); break;
                case 6: mostrarLista(parque.getBuceadores()); break;
                case 0: break;
                default: System.out.println("Opcion invalida");
            }
        } while (op != 0);
    }

    private static void mostrarLista(ArrayList<?> lista) {
        if (lista.isEmpty()) {
            System.out.println("no hay animales en esta lista");
            return;
        }
        for (Object o : lista) {
            ((Animal) o).mostrarInformacion();
        }
    }

    // ejecutamos actividad
    private static void ejecutarActividad() {
        int op;
        do {
            System.out.println("1. Volar  2. Nadar  3. Caminar");
            System.out.println("4. Trepar  5. Correr  6. Bucear  0. Volver");
            op = leerOpcion();
            if (op >= 1 && op <= 6) {
                realizarActividad(op);
            } else if (op != 0) {
                System.out.println("Opcion invalida");
            }
        } while (op != 0);
    }

    private static void realizarActividad(int op) {
        Animal a = pedirAnimal();
        if (a == null) return;
        switch (op) {
            case 1:
                if (a instanceof Volador) ((Volador) a).volar();
                else noSoportada(a, "volar");
                break;
            case 2:
                if (a instanceof Nadador) ((Nadador) a).nadar();
                else noSoportada(a, "nadar");
                break;
            case 3:
                if (a instanceof Caminante) ((Caminante) a).caminar();
                else noSoportada(a, "caminar");
                break;
            case 4:
                if (a instanceof Trepador) ((Trepador) a).trepar();
                else noSoportada(a, "trepar");
                break;
            case 5:
                if (a instanceof Corredor) ((Corredor) a).correr();
                else noSoportada(a, "correr");
                break;
            case 6:
                if (a instanceof Buceador) ((Buceador) a).bucear();
                else noSoportada(a, "bucear");
                break;
        }
        System.out.println("Energia actual de " + a.getNombre() + ": " + a.getEnergia());
    }

    private static void noSoportada(Animal a, String accion) {
        System.out.println("Capacidad no soportada: " + a.getNombre() + " no puede " + accion);
    }

    // alimentar y descanzar
    private static void alimentarAnimal() {
        Animal a = pedirAnimal();
        if (a == null) return;
        System.out.println("1. Alimentar normal (+20)  2. Alimentar con cantidad (+5 por unidad)");
        int op = leerEntero("Opcion: ");
        try {
            if (op == 1) {
                a.alimentar();
            } else if (op == 2) {
                a.alimentar(leerEntero("Cantidad: "));
            } else {
                System.out.println("Opcion invalida");
                return;
            }
            System.out.println("Energia actual: " + a.getEnergia());
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }

    private static void descansarAnimal() {
        Animal a = pedirAnimal();
        if (a == null) return;
        System.out.println("1. Descansar normal (+10)  2. Descansar con minutos (+1 por minuto)");
        int op = leerEntero("opcion: ");
        try {
            if (op == 1) {
                a.descansar();
            } else if (op == 2) {
                a.descansar(leerEntero("minutos: "));
            } else {
                System.out.println("opcion invalida");
                return;
            }
            System.out.println("energia actual: " + a.getEnergia());
        } catch (IllegalArgumentException e) {
            System.out.println("rechazado: " + e.getMessage());
        }
    }

    // duplicar
    private static void duplicarAnimal() {
        Animal a = pedirAnimal();
        if (a == null) return;
        Animal copia = parque.duplicar(a.getId());
        System.out.println("copia registrada con ID " + copia.getId());
        copia.mostrarInformacion();
    }

    // varias capacidades
    private static void mostrarVariasCapacidades() {
        boolean hay = false;
        for (Animal a : parque.getAnimales()) {
            if (ParqueFauna.contarCapacidades(a) >= 2) {
                a.mostrarInformacion();
                hay = true;
            }
        }
        if (!hay) {
            System.out.println("no hay animales con varias capacidades");
        }
    }
}