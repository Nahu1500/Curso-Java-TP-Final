public class Policia {
    private String nombre;
    private String apellido;
    private int legajo;
    private Escuadron escuadron;
    private Arma arma;

    public Policia(String nombre, String apellido, int legajo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.legajo = legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getLegajo() {
        return legajo;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public Escuadron getEscuadron() {
        return escuadron;
    }

    void setEscuadron(Escuadron escuadron) {
        this.escuadron = escuadron;
    }

    public Arma getArma() {
        return arma;
    }

    /**
     * @throws IllegalArgumentException si el arma es null
     * @throws IllegalStateException si el policia o el arma ya tienen una asignacion
     */
    public void asignarArma(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("No se puede asignar un arma null.");
        }
        // Las relaciones invalidas se rechazan para preservar la asignacion unica en ambos lados.
        if (this.arma != null) {
            throw new IllegalStateException("El policia ya tiene un arma asignada.");
        }
        if (arma.getPolicia() != null) {
            throw new IllegalStateException("El arma ya esta asignada a un policia.");
        }

        this.arma = arma;
        arma.setPolicia(this);
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (Legajo: " + legajo + ")";
    }
}
