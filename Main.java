public class Main {
    public static void main(String[] args) {

        Object[] paturi = new Object[10];
        Object[] canapele = new Object[10];

        for (int i = 0; i < 10; i++) {
            paturi[i] = new Pat(i+1, "Ikea", "Lemn", 1500+i*100, 200, 160, "Normala");
            canapele[i] = new Canapea(i+11, "Ikea", "Textil", 2500+i*100, 3, true, "Gri");
        }

        for (Object p : paturi)
            System.out.println(p);

        for (Object c : canapele)
            System.out.println(c);
    }
}