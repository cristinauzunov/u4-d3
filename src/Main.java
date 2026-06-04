import E1.E1;
import E2.Chiamata;
import E2.E2;

public class Main {

    public static void stampaRettangolo(E1 r) {
        System.out.println("Area: " + r.calcolaArea());
        System.out.println("Perimetro: " + r.calcolaPerimetro());
    }

    public static void stampaDueRettangoli(E1 r1, E1 r2) {
        System.out.println("Rettangolo 1:");
        System.out.println("Area: " + r1.calcolaArea());
        System.out.println("Perimetro: " + r1.calcolaPerimetro());

        System.out.println("Rettangolo 2:");
        System.out.println("Area: " + r2.calcolaArea());
        System.out.println("Perimetro: " + r2.calcolaPerimetro());

        System.out.println("Somma aree: " + (r1.calcolaArea() + r2.calcolaArea()));
        System.out.println("Somma perimetri: " + (r1.calcolaPerimetro() + r2.calcolaPerimetro()));
    }

    static void main() {
        E1 r1 = new E1(5, 3);
        E1 r2 = new E1(8, 4);

        stampaRettangolo(r1);
        System.out.println("---");
        stampaDueRettangoli(r1, r2);

        E2 sim = new E2("3331234567");

        Chiamata[] chiamate = new Chiamata[5];
        chiamate[0] = new Chiamata(5, "3339876543");
        chiamate[1] = new Chiamata(2, "3331112233");
        chiamate[2] = new Chiamata(8, "3334455667");
        chiamate[3] = new Chiamata(1, "3337778899");
        chiamate[4] = new Chiamata(3, "3330001122");

        sim.setListaChiamate(chiamate);
        sim.stampaDati();
    }
}
