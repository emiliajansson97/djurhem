public class Main {
    public static void main(String[] args) {
        System.out.println("Katthemmet öppnar!");
        Katt alfred = new Katt("Alfred", 7.5, "katt", "kattmat", "Maine coon");
        Hund boris = new Hund("Boris", 12, "hund", "hundmat", "Bulldog");
        Fisk nemo = new Fisk("Nemo", 0.2, "fisk", "flingor", "clownfisk");
        skrivsin(alfred);
        skrivsin(boris);
        skrivsin(nemo);
        boris.andraVikt(0);
        boris.fakta();
        boris.andraVikt(3);
        boris.fakta();

        System.out.println("Djurhemmet stänger ");
        System.out.println("Antal djur " + Djur.getAntalDjur());
        Djur[] namnlista = {alfred, boris, nemo};
        for (int i = 0; i < namnlista.length; i++) {
            System.out.println(namnlista[i].getNamn());
        }

    }
    public static void skrivsin(Djur a) {
        a.valkommen();
        a.fakta();
    }

}
