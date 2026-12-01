# TP Final – Sistema de gestion de personal y armamento policial

Proyecto de Java para administrar un escuadron policial, sus integrantes y las armas asignadas. Modela clases, encapsulamiento, herencia, un enum, colecciones `ArrayList` y la comparacion de armas largas.

## Estructura

```text
src/
├── EstadoArma.java
├── Policia.java
├── Arma.java
├── ArmaCorta.java
├── ArmaLarga.java
├── Escuadron.java
└── Main.java
```

`Arma` es la clase abstracta base de `ArmaCorta` y `ArmaLarga`. `Escuadron` contiene listas de armas y policias. `Policia` y `Arma` mantienen sus referencias de asignacion.

## Relaciones y validaciones

Las relaciones se establecen con `Policia.asignarArma`, `Escuadron.agregarPolicia` y `Escuadron.agregarArma`. Los argumentos `null` se rechazan con `IllegalArgumentException`. Las asignaciones que rompen la relacion unica (un arma por policia, un policia por arma y un escuadron por policia) se rechazan con `IllegalStateException`; agregar dos veces la misma arma al escuadron tambien se rechaza con esa excepcion. Las referencias de ambos lados se actualizan juntas para las asignaciones validas. Las listas devueltas por los getters son copias para evitar modificaciones externas de las colecciones del escuadron.

## Compilar y ejecutar

Desde la carpeta raiz del proyecto, con JDK 17 o superior:

```bash
javac -d out src/*.java
java -cp out Main
```

En Windows PowerShell, tambien se puede compilar con:

```powershell
javac -d out src\*.java
java -cp out Main
```

## Ejemplo de salida

```text
=== Escuadron ===
Escuadron Alfa - Comisaria 1ra Tres de Febrero

=== Cantidad de integrantes ===
4

=== Listado de armas ===
- Marca: Bersa, calibre: 9.0 mm, capacidad: 17, alcance: 250 m, estado: EN_USO, policia: Juan Perez (Legajo: 1001), automatica: false
- Marca: Taurus, calibre: 8.0 mm, capacidad: 12, alcance: 200 m, estado: NUEVA, policia: Maria Gomez (Legajo: 1002), automatica: true
- Marca: FM, calibre: 7.62 mm, capacidad: 20, alcance: 800 m, estado: EN_USO, policia: Luis Fernandez (Legajo: 1003), sello RENAR: true, descripcion de uso: Servicio de patrullaje, nivel: 2
- Marca: Mossberg, calibre: 12.0 mm, capacidad: 5, alcance: 500 m, estado: EN_MANTENIMIENTO, policia: Sin asignar, sello RENAR: true, descripcion de uso: Uso autorizado en operativos, nivel: 4

=== Armas en condiciones ===
1

=== Alcance de las armas cortas ===
Bersa: puede disparar a mas de 200 m: true
Taurus: puede disparar a mas de 200 m: false

=== Comparacion de armas largas ===
El arma de nivel 2 es menor que la de nivel 4.

=== Prueba de validacion ===
No se pudo crear el arma: El nivel debe estar entre 1 y 5, pero se recibio: 7

=== Prueba de asignacion invalida ===
No se pudo asignar el arma: El arma ya esta asignada a un policia.
```
