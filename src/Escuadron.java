import java.util.ArrayList;

public class Escuadron {
    private String nombre;
    private String comisaria;
    private ArrayList<Policia> policias;
    private ArrayList<Arma> armas;

    public Escuadron(String nombre, String comisaria) {
        this.nombre = nombre;
        this.comisaria = comisaria;
        this.policias = new ArrayList<Policia>();
        this.armas = new ArrayList<Arma>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComisaria() {
        return comisaria;
    }

    public void setComisaria(String comisaria) {
        this.comisaria = comisaria;
    }

    public ArrayList<Policia> getPolicias() {
        return new ArrayList<Policia>(policias);
    }

    public ArrayList<Arma> getArmas() {
        return new ArrayList<Arma>(armas);
    }

    public int cantidadIntegrantes() {
        return policias.size();
    }

    /**
     * @throws IllegalArgumentException si el policia es null
     * @throws IllegalStateException si ya pertenece a un escuadron
     */
    public void agregarPolicia(Policia p) {
        if (p == null) {
            throw new IllegalArgumentException("No se puede agregar un policia null.");
        }
        // Las relaciones invalidas se rechazan para que el policia pertenezca a un solo escuadron.
        if (p.getEscuadron() != null) {
            throw new IllegalStateException("El policia ya pertenece a un escuadron.");
        }

        policias.add(p);
        p.setEscuadron(this);
    }

    /**
     * @throws IllegalArgumentException si el arma es null
     * @throws IllegalStateException si el arma ya esta en la lista
     */
    public void agregarArma(Arma a) {
        if (a == null) {
            throw new IllegalArgumentException("No se puede agregar un arma null.");
        }
        if (armas.contains(a)) {
            throw new IllegalStateException("El arma ya pertenece a este escuadron.");
        }
        armas.add(a);
    }

    public void listarArmas() {
        for (Arma arma : armas) {
            System.out.println("- " + arma);
        }
    }

    public int cantidadArmasEnCondiciones() {
        int cantidad = 0;
        for (Arma arma : armas) {
            if (arma.estaEnCondiciones()) {
                cantidad++;
            }
        }
        return cantidad;
    }

    @Override
    public String toString() {
        return nombre + " - " + comisaria;
    }
}
