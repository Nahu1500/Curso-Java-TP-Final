public class Main {
    public static void main(String[] args) {
        Escuadron escuadron = new Escuadron(
                "Escuadron Alfa", "Comisaria 1ra Tres de Febrero");

        Policia policia1 = new Policia("Juan", "Perez", 1001);
        Policia policia2 = new Policia("Maria", "Gomez", 1002);
        Policia policia3 = new Policia("Luis", "Fernandez", 1003);
        Policia policia4 = new Policia("Ana", "Lopez", 1004);

        ArmaCorta armaCorta1 = new ArmaCorta(
                "Bersa", 9.0, 17, 250, EstadoArma.EN_USO, false);
        ArmaCorta armaCorta2 = new ArmaCorta(
                "Taurus", 8.0, 12, 200, EstadoArma.NUEVA, true);
        ArmaLarga armaLarga1 = new ArmaLarga(
                "FM", 7.62, 20, 800, EstadoArma.EN_USO, true,
                "Servicio de patrullaje", 2);
        ArmaLarga armaLarga2 = new ArmaLarga(
                "Mossberg", 12.0, 5, 500, EstadoArma.EN_MANTENIMIENTO, true,
                "Uso autorizado en operativos", 4);

        policia1.asignarArma(armaCorta1);
        policia2.asignarArma(armaCorta2);
        policia3.asignarArma(armaLarga1);

        escuadron.agregarPolicia(policia1);
        escuadron.agregarPolicia(policia2);
        escuadron.agregarPolicia(policia3);
        escuadron.agregarPolicia(policia4);

        escuadron.agregarArma(armaCorta1);
        escuadron.agregarArma(armaCorta2);
        escuadron.agregarArma(armaLarga1);
        escuadron.agregarArma(armaLarga2);

        System.out.println("=== Escuadron ===");
        System.out.println(escuadron);
        System.out.println("\n=== Cantidad de integrantes ===");
        System.out.println(escuadron.cantidadIntegrantes());

        System.out.println("\n=== Listado de armas ===");
        escuadron.listarArmas();

        System.out.println("\n=== Armas en condiciones ===");
        System.out.println(escuadron.cantidadArmasEnCondiciones());

        System.out.println("\n=== Alcance de las armas cortas ===");
        System.out.println(armaCorta1.getMarca() + ": puede disparar a mas de 200 m: "
                + armaCorta1.puedeDispararAMasDe200m());
        System.out.println(armaCorta2.getMarca() + ": puede disparar a mas de 200 m: "
                + armaCorta2.puedeDispararAMasDe200m());

        System.out.println("\n=== Comparacion de armas largas ===");
        int comparacion = armaLarga1.compareTo(armaLarga2);
        if (comparacion > 0) {
            System.out.println("El arma de nivel " + armaLarga1.getNivel()
                    + " es mayor que la de nivel " + armaLarga2.getNivel() + ".");
        } else if (comparacion < 0) {
            System.out.println("El arma de nivel " + armaLarga1.getNivel()
                    + " es menor que la de nivel " + armaLarga2.getNivel() + ".");
        } else {
            System.out.println("Las armas largas tienen el mismo nivel.");
        }

        System.out.println("\n=== Prueba de validacion ===");
        try {
            new ArmaLarga("Marca de prueba", 9.0, 10, 300, EstadoArma.NUEVA,
                    false, "Prueba de nivel invalido", 7);
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo crear el arma: " + e.getMessage());
        }

        System.out.println("\n=== Prueba de asignacion invalida ===");
        try {
            policia4.asignarArma(armaCorta1);
        } catch (IllegalStateException e) {
            System.out.println("No se pudo asignar el arma: " + e.getMessage());
        }
    }
}
