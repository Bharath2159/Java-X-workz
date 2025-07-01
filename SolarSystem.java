class SolarSystem {
    static int noOfPlanets;
    static String nearToSun;
    static String smaPla;
    static String bigPla;
    static String hotPla;
    static String redPla;
    static String coldePla;
    static String watBlue;
    static String yelPla;

    public static void main(String planet[]) {
        System.out.println("Number of planets: " + noOfPlanets);
        noOfPlanets = 8;
        System.out.println("Number of planets: " + noOfPlanets);

        System.out.println("Nearest planet to sun: " + nearToSun);
        nearToSun = "Mercury";
        System.out.println("Nearest planet to sun: " + nearToSun);

        System.out.println("Smallest planet: " + smaPla);
        smaPla = "Mercury";
        System.out.println("Smallest planet: " + smaPla);

        System.out.println("Biggest planet in solar system: " + bigPla);
        bigPla = "Jupiter";
        System.out.println("Biggest planet in solar system: " + bigPla);

        System.out.println("Hottest planet: " + hotPla);
        hotPla = "Venus";
        System.out.println("Hottest planet: " + hotPla);

        System.out.println("Red planet: " + redPla);
        redPla = "Mars";
        System.out.println("Red planet: " + redPla);

        System.out.println("Cold planet: " + coldePla);
        coldePla = "Uranus";
        System.out.println("Cold planet: " + coldePla);

        System.out.println("A planet with water and blue color: " + watBlue);
        watBlue = "Earth";
        System.out.println("A planet with water and blue color: " + watBlue);

        System.out.println("Yellow planet: " + yelPla);
        yelPla = "Venus";
        System.out.println(yelPla + ", a planet is in yellow color");
    }
}
