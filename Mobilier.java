public abstract class Mobilier {
    private int id;
    private String producator, material;
    private double pret;

    public Mobilier() {
        this(0, "", "", 0);
    }

    public Mobilier(int id, String producator, String material, double pret) {
        this.id = id;
        this.producator = producator;
        this.material = material;
        this.pret = pret;
    }

    public Mobilier(Mobilier m) {
        this(m.id, m.producator, m.material, m.pret);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getProducator() { return producator; }
    public void setProducator(String p) { producator = p; }

    public String getMaterial() { return material; }
    public void setMaterial(String m) { material = m; }

    public double getPret() { return pret; }
    public void setPret(double p) { pret = p; }

    public abstract double calculeazaPretFinal();
    public abstract void descriereUtilizare();

    @Override
    public String toString() {
        return id + " " + producator + " " + material + " " + pret;
    }
}