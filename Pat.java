public class Pat extends Mobilier {
    private double lungime, latime;
    private String tipSaltea;

    public Pat() {
        this(0, "", "", 0, 0, 0, "");
    }

    public Pat(int id, String producator, String material,
               double pret, double lungime, double latime, String tipSaltea) {
        super(id, producator, material, pret);
        this.lungime = lungime;
        this.latime = latime;
        this.tipSaltea = tipSaltea;
    }

    public Pat(Pat p) {
        super(p);
        lungime = p.lungime;
        latime = p.latime;
        tipSaltea = p.tipSaltea;
    }

    public double getLungime() { return lungime; }
    public void setLungime(double l) { lungime = l; }

    public double getLatime() { return latime; }
    public void setLatime(double l) { latime = l; }

    public String getTipSaltea() { return tipSaltea; }
    public void setTipSaltea(String t) { tipSaltea = t; }

    @Override
    public double calculeazaPretFinal() { return getPret(); }

    @Override
    public void descriereUtilizare() {
        System.out.println("Pat pentru dormit");
    }

    @Override
    public String toString() {
        return super.toString() + " " + lungime + " " + latime + " " + tipSaltea;
    }
}