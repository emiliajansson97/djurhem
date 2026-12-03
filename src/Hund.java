public class Hund extends Djur{
    private String ras;

    public Hund(String namn, double vikt, String typ, String mat, String ras) {
        super(namn, vikt, typ, mat);
        this.ras = ras;
    }

    @Override
    public void fakta() {
        System.out.println(getNamn() + " är en " + getTyp() + ", " + ras + " som väger " + getVikt() + " kg. " + getNamn() + " äter " + getMat());
    }
}
