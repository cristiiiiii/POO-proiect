import java.util.Scanner;

public class Main {

    public static void afisarePaturi(Object[] paturi, double limita) {
        for (Object p : paturi) {
            Pat pat = (Pat) p;
            double suprafata = pat.getLungime() * pat.getLatime() / 10000;

            if (suprafata > limita)
                System.out.println(pat + " Suprafata: " + suprafata + " mp");
        }
    }

    public static void afisareCanapele(Object[] canapele, int limita) {
        for (Object c : canapele) {
            Canapea canapea = (Canapea) c;

            if (canapea.getNumarLocuri() > limita)
                System.out.println(canapea);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Object[] paturi = new Object[10];
        Object[] canapele = new Object[10];

        for (int i = 0; i < 10; i++) {
            paturi[i] = new Pat(i+1, "Ikea", "Lemn",
                1500+i*100, 200, 30+i*10, "Normala");

            canapele[i] = new Canapea(i+11, "Ikea", "Textil",
                2500+i*100, 1+i%5, true, "Gri");
        }

        System.out.println("Introdu suprafata minima:");
        double suprafata = sc.nextDouble();

        afisarePaturi(paturi, suprafata);

        System.out.println("Introdu numarul minim de locuri:");
        int locuri = sc.nextInt();

        afisareCanapele(canapele, locuri);

        sc.close();
    }
}