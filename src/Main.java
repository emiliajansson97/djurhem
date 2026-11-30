public class Main {
    public static void main(String[] args) {
        System.out.println("Katthemmet öppnar!");
        Katt alfred = new Katt("Alfred", 7, "katt", "kattmat", "Maine coon");
        Hund boris = new Hund("Boris", 12, "hund", "hundmat", "Bulldog");
        skrivsin(alfred);
        skrivsin(boris);
        boris.andraVikt(0);
        boris.fakta();
        boris.andraVikt(3);
        boris.fakta();

        System.out.println("Djurhemmet stänger ");
        System.out.println("Antal djur " + Djur.getAntalDjur());
        Djur[] namnlista = {alfred, boris};
        for (int i = 0; i < namnlista.length; i++) {
            System.out.println(namnlista[i].getNamn());
        }



    }
    public static void skrivsin(Djur a) {
        a.valkommen();
        a.fakta();
    }

}
