public class Canapea extends Mobilier {
    private int numarLocuri;
    private boolean extensibila;
    private String culoare;

    public Canapea() {
        this(0, "", "", 0, 0, false, "");
    }

    public Canapea(int id, String producator, String material,
                   double pret, int numarLocuri, boolean extensibila, String culoare) {
        super(id, producator, material, pret);
        this.numarLocuri = numarLocuri;
        this.extensibila = extensibila;
        this.culoare = culoare;
    }

    public Canapea(Canapea c) {
        super(c);
        numarLocuri = c.numarLocuri;
        extensibila = c.extensibila;
        culoare = c.culoare;
    }

    public int getNumarLocuri() { return numarLocuri; }
    public void setNumarLocuri(int n) { numarLocuri = n; }

    public boolean getExtensibila() { return extensibila; }
    public void setExtensibila(boolean e) { extensibila = e; }

    public String getCuloare() { return culoare; }
    public void setCuloare(String c) { culoare = c; }

    @Override
    public double calculeazaPretFinal() { return getPret(); }

    @Override
    public void descriereUtilizare() {
        System.out.println("Canapea pentru relaxare");
    }

    @Override
    public String toString() {
        return super.toString() + " " + numarLocuri + " " + extensibila + " " + culoare;
    }
}