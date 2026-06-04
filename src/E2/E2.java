package E2;

public class E2 {
    private String numeroDiTelefono;
    private double credito;
    private Chiamata[] listaChiamate;

    public E2(String numeroDiTelefono) {
        this.numeroDiTelefono = numeroDiTelefono;
        this.credito = 0;
        this.listaChiamate = new Chiamata[5];
    }

    public void setListaChiamate(Chiamata[] listaChiamate) {
        this.listaChiamate = listaChiamate;
    }

    public void stampaDati() {
        System.out.println("Numero: " + numeroDiTelefono);
        System.out.println("Credito: " + credito + " euro");
        System.out.println("Ultime chiamate:");
        for (int i = 0; i < listaChiamate.length; i++) {
            if (listaChiamate[i] != null) {
                System.out.println("  - Numero: " + listaChiamate[i].getNumeroChiamato() + ", Durata: " + listaChiamate[i].getDurata() + " min");
            }
        }
    }
}