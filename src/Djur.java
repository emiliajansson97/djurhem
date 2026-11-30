public abstract class Djur {
    private String namn;
    private double vikt;
    private final String typ;
    private String mat;
    private static int antalDjur = 0;

    public Djur(String namn, double vikt, String typ, String mat) {
        this.namn = namn;
        this.vikt = vikt;
        this.typ = typ;
        this.mat = mat;

        antalDjur++;
    }
    public static int getAntalDjur() {
        return antalDjur;
    }
    public String getTyp() {
        return typ;
    }
    public String getNamn() {
        return namn;
    }
    public double getVikt() {
        return vikt;
    }
    public String getMat() {
        return mat;
    }

    public boolean andraVikt(double nyVikt) {
        if(nyVikt <= 0) {
            System.out.println("Vikten kan inte vara 0 eller mindre. Vikten har inte ändrats");
            return false;
        }else {
            System.out.println("vikten har ändrats");
            vikt = nyVikt;
            return true;
        }
    }

    public void valkommen() {
        System.out.println("Vi hälsar " + getNamn() + " välkommen!");
    }

    public abstract void fakta();


}
