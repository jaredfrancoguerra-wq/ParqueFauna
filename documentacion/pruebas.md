# Pruebas de funcionamiento - Parque de Fauna

Las pruebas se ejecutaron desde el menú interactivo (`app.Main`) en IntelliJ IDEA.
Resultado: 16 de 16 pruebas exitosas.

| N.º | Caso | Pasos realizados | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|---|---|
| 1 | Registrar animal válido | Opción 1, Pato, id 1, nombre "donal", edad 2, peso 3.5, energía 100 | Registro exitoso | Registro exitoso | OK |
| 2 | ID existente | Opción 1, Pato con id 1 | Rechazado | Rechazado: ya existe un animal con ese ID | OK |
| 3 | Edad negativa | Opción 1, Pato con edad -1 | Rechazada | Rechazado: la edad no puede ser negativa | OK |
| 4 | Peso negativo | Opción 1, Pato con peso -5 | Rechazado | Rechazado: el peso debe ser mayor a 0 | OK |
| 5 | Buscar animal inexistente | Opción 3, id 99 | Mensaje informativo | no existe un animal con ese ID | OK |
| 6 | Pato vuela con energía 100 | Opción 10, Volar, id 1 | 85 | donal esta volando. Energia actual de donal: 85 | OK |
| 7 | Elefante intenta volar | Opción 10, Volar, id 2 (Elefante "coco") | Capacidad no soportada | Capacidad no soportada: coco no puede volar | OK |
| 8 | Delfín nada con energía 5 | Opción 5 para poner energía 5 al Delfín (id 3); opción 10, Nadar, id 3 | Energía insuficiente | energia insuficiente. Energia actual de teo: 5 | OK |
| 9 | Alimentar sin parámetros con energía 90 | Opción 11, alimentar normal, id 4 (Perro "ares" con energía 90) | 100 | Energia actual: 100 | OK |
| 10 | Descansar 30 min con energía 80 | Opción 12, descansar con minutos, id 5 (Lobo "hades" con energía 80), 30 minutos | 100 | energia actual: 100 | OK |
| 11 | Duplicar animal | Opción 13, id 1 | Objeto independiente | copia registrada con ID 6 | OK |
| 12 | Modificar copia | Opción 5 sobre la copia (id 6), nuevo nombre "daysi"; luego opción 3 con id 1 y con id 6 | Original sin cambios | El original (id 1) sigue como "donal" y la copia (id 6) quedó como "daysi" | OK |
| 13 | Eliminar animal | Opción 13 sobre la copia (id 6) para crear el id 7; opción 6, id 7; luego opciones 2 y 9 (Voladores) | Colecciones actualizadas | animal eliminado. La opción 2 ya no muestra el id 7 (quedan los ids 1 a 6) y la lista de voladores solo muestra los ids 1 y 6 | OK |
| 14 | Clasificar varias capacidades | Opción 14; opción 9 con Voladores, Nadadores y Buceadores | Listas correspondientes | La opción 14 mostró los animales con dos o más capacidades (Pato, Delfín, Perro, Lobo y la copia del Pato). Voladores: solo los Patos. Nadadores: Patos, Delfín y Perro. Buceadores: Delfín | OK |
| 15 | Estadísticas sin animales | Opción 15 con el programa recién iniciado | Sin errores | no hay animales registrados | OK |
| 16 | Opción inválida | Opción 16 en el menú principal (y opción 7 en el submenú de capacidades) | Mensaje y retorno al menú | Opcion invalida, y el programa volvió al menú | OK |