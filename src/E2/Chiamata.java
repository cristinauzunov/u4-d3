package E2;

public class Chiamata {
    private int durata;
    private String numeroChiamato;

    public Chiamata(int durata, String numeroChiamato) {
        this.durata = durata;
        this.numeroChiamato = numeroChiamato;
    }

    public int getDurata() { return durata; }
    public String getNumeroChiamato() { return numeroChiamato; }
}