public class ArmaLarga extends Arma implements Comparable<ArmaLarga> {
    private boolean tieneSelloRenar;
    private String descripcionUso;
    private int nivel;

    public ArmaLarga(String marca, double calibre, int capacidadMuniciones, int alcanceMetros,
                     EstadoArma estado, boolean tieneSelloRenar, String descripcionUso, int nivel) {
        super(marca, calibre, capacidadMuniciones, alcanceMetros, estado);
        this.tieneSelloRenar = tieneSelloRenar;
        this.descripcionUso = descripcionUso;
        setNivel(nivel);
    }

    public boolean isTieneSelloRenar() {
        return tieneSelloRenar;
    }

    public void setTieneSelloRenar(boolean tieneSelloRenar) {
        this.tieneSelloRenar = tieneSelloRenar;
    }

    public String getDescripcionUso() {
        return descripcionUso;
    }

    public void setDescripcionUso(String descripcionUso) {
        this.descripcionUso = descripcionUso;
    }

    public int getNivel() {
        return nivel;
    }

    /**
     * @throws IllegalArgumentException si el nivel no esta entre 1 y 5
     */
    public void setNivel(int nivel) {
        if (nivel < 1 || nivel > 5) {
            throw new IllegalArgumentException(
                    "El nivel debe estar entre 1 y 5, pero se recibio: " + nivel);
        }
        this.nivel = nivel;
    }

    @Override
    public int compareTo(ArmaLarga otra) {
        return Integer.compare(this.nivel, otra.nivel);
    }

    @Override
    public String toString() {
        return super.toString()
                + ", sello RENAR: " + tieneSelloRenar
                + ", descripcion de uso: " + descripcionUso
                + ", nivel: " + nivel;
    }
}
