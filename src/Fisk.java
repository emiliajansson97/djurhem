public class Fisk extends Djur{
    private String art;

    public Fisk(String namn, double vikt, String typ, String mat, String art){
        super(namn, vikt, typ, mat);
        this.art = art;

    }

    @Override
    public void fakta() {
        System.out.println(getNamn() + " är en " + getTyp() + ", " + art + " som väger " + getVikt() + " kg. " + getNamn() + " äter " + getMat());
    }
}
