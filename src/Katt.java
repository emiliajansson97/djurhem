public class Katt extends Djur{
    private String ras;

    public Katt(String namn, double vikt,String typ,String mat, String ras){
        super(namn, vikt, typ, mat);
        this.ras = ras;
    }

    @Override
    public void fakta() {
        System.out.println(getNamn() + " är en " + getTyp() + ", " + ras + " som väger " + getVikt() + " kg. " + getNamn() + " äter " + getMat());
    }
}
