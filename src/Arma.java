public abstract class Arma {
    private String marca;
    private double calibre;
    private int capacidadMuniciones;
    private int alcanceMetros;
    private EstadoArma estado;
    private Policia policia;

    /**
     * Crea un arma sin policia asignado.
     */
    public Arma(String marca, double calibre, int capacidadMuniciones, int alcanceMetros, EstadoArma estado) {
        this.marca = marca;
        this.calibre = calibre;
        this.capacidadMuniciones = capacidadMuniciones;
        this.alcanceMetros = alcanceMetros;
        this.estado = estado;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getCalibre() {
        return calibre;
    }

    public void setCalibre(double calibre) {
        this.calibre = calibre;
    }

    public int getCapacidadMuniciones() {
        return capacidadMuniciones;
    }

    public void setCapacidadMuniciones(int capacidadMuniciones) {
        this.capacidadMuniciones = capacidadMuniciones;
    }

    public int getAlcanceMetros() {
        return alcanceMetros;
    }

    public void setAlcanceMetros(int alcanceMetros) {
        this.alcanceMetros = alcanceMetros;
    }

    public EstadoArma getEstado() {
        return estado;
    }

    public void setEstado(EstadoArma estado) {
        this.estado = estado;
    }

    public Policia getPolicia() {
        return policia;
    }

    void setPolicia(Policia policia) {
        this.policia = policia;
    }

    public boolean estaEnCondiciones() {
        return estado == EstadoArma.EN_USO && calibre >= 9;
    }

    @Override
    public String toString() {
        String datosPolicia = policia == null
                ? "Sin asignar"
                : policia.getNombre() + " " + policia.getApellido()
                        + " (Legajo: " + policia.getLegajo() + ")";
        return "Marca: " + marca
                + ", calibre: " + calibre + " mm"
                + ", capacidad: " + capacidadMuniciones
                + ", alcance: " + alcanceMetros + " m"
                + ", estado: " + estado
                + ", policia: " + datosPolicia;
    }
}
