package E1;

public class E1 {
    private double altezza;
    private double larghezza;

    public E1(double altezza, double larghezza) {
        this.altezza = altezza;
        this.larghezza = larghezza;
    }

    public double getAltezza() { return altezza; }
    public double getLarghezza() { return larghezza; }

    public double calcolaArea() {
        return altezza * larghezza;
    }

    public double calcolaPerimetro() {
        return 2 * (altezza + larghezza);
    }
}