# Sistema de gestión de un Parque de Fauna

nombre : Jared Franco fecha :13/13/26

Proyecto en Java de Programación Orientada a Objetos. Permite registrar,
consultar, clasificar y administrar animales de un parque, controlar su
energía y alimentación, ejecutar actividades y generar estadísticas.

## Estructura

- `app/Main.java`: menú interactivo con Scanner.
- `contratos/`: seis interfaces (Volador, Nadador, Caminante, Trepador, Corredor, Buceador).
- `modelo/`: clase abstracta Animal, clases abstractas intermedias
  (Mamifero, Ave, Reptil, Pez, Invertebrado) y 27 animales concretos.
- `servicios/ParqueFauna.java`: colecciones y lógica del parque.
- `documentacion/`: matriz de capacidades y pruebas.
- `diagramas/`: diagrama UML.

## Compilación

Desde la carpeta raíz del proyecto:

    javac -d out -sourcepath src src/app/Main.java

## Ejecución

    java -cp out app.Main

También se puede ejecutar desde IntelliJ IDEA con el botón Run sobre `Main`.

## Respuestas

**1. ¿Qué ventajas proporciona la herencia multinivel?**
Permite reutilizar código en varios niveles: Animal define lo común a todos,
las clases intermedias (Mamifero, Ave...) agregan atributos de su grupo y cada
animal concreto solo escribe lo propio. Así se evita repetir código y se
organiza la jerarquía de forma lógica.

**2. ¿Por qué las capacidades son interfaces?**
Porque una capacidad (volar, nadar) no depende de la jerarquía: un Pato y un
Murciélago vuelan, pero uno es Ave y el otro Mamífero. Con interfaces cada
animal implementa solo las capacidades que realmente tiene y puede tener varias,
algo que la herencia simple de clases no permite.

**3. ¿Qué diferencia existe entre extends e implements?**
`extends` se usa para heredar de una clase y solo se puede heredar de una.
`implements` se usa para cumplir una o varias interfaces, comprometiéndose a
escribir sus métodos.

**4. ¿Por qué un animal puede pertenecer a varias colecciones?**
Porque las colecciones guardan referencias al mismo objeto, no copias. Un Pato
está en la lista general, en el HashMap por id y en las listas de voladores,
nadadores y caminantes al mismo tiempo, ya que cumple esas interfaces.

**5. ¿Qué ventaja proporciona el retorno covariante?**
Permite que `copia()` devuelva el tipo concreto (por ejemplo, Pato) en lugar
de Animal. Así no hace falta hacer casting al duplicar y se conserva el tipo
real del objeto.

**6. ¿Por qué usar instanceof antes de un casting?**
Para verificar que el objeto realmente es de ese tipo. Si se hace casting de
un Elefante a Volador sin comprobar, se produce un ClassCastException.

**7. ¿Qué ventajas ofrece HashMap frente a ArrayList al buscar por ID?**
HashMap localiza el elemento directamente por su clave, sin recorrer toda la
colección. ArrayList obliga a revisar uno por uno, lo que se vuelve lento con
muchos animales. Además, el HashMap permite comprobar si un id ya existe al instante.

**8. ¿Cómo incorporar una nueva especie sin modificar las clases existentes?**
Creando una clase nueva que herede de la clase intermedia correspondiente e
implemente las interfaces que le correspondan. Las clases existentes no se
tocan. Solo se agrega la opción de crearla en el menú.