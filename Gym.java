class Gym {

    static String thingOne;
    static String thingTwo;
    static String thingThree;
    static int noOfThings;
    static String address;
    static long conNo;
    static String name;
    static int id;
    static float ratings;
    static String type;
    static int trainerCount;
    static double monthlyFee;
    static boolean lockerAvailable;
    static String facilities;

    public static void main(String args[]) {

        System.out.println("Gym Name: " + name);
        name = "Be fit";
        System.out.println("Gym Name: " + name);

        System.out.println("Number of Things: " + noOfThings);
        noOfThings = 10;
        System.out.println("Number of Things: " + noOfThings);

        System.out.println("Thing One: " + thingOne);
        thingOne = "Dumbbells";
        System.out.println("Thing One: " + thingOne);

        System.out.println("Thing Two: " + thingTwo);
        thingTwo = "Yoga mats";
        System.out.println("Thing Two: " + thingTwo);

        System.out.println("Thing Three: " + thingThree);
        thingThree = "Jump ropes";
        System.out.println("Thing Three: " + thingThree);

        System.out.println("Gym Address: " + address);
        address = "Vijayanagar";
        System.out.println("Gym Address: " + address);

        System.out.println("Contact Number: " + conNo);
        conNo = 8987898780L;
        System.out.println("Contact Number: " + conNo);

        System.out.println("Gym ID: " + id);
        id = 65;
        System.out.println("Gym ID: " + id);

        System.out.println("Ratings: " + ratings);
        ratings = 5.0f;
        System.out.println("Ratings: " + ratings);

        System.out.println("Gym Type: " + type);
        type = "Premium gym";
        System.out.println("Gym Type: " + type);

        System.out.println("Trainer Count: " + trainerCount);
        trainerCount = 6;
        System.out.println("Trainer Count: " + trainerCount);

        System.out.println("Monthly Fee: ₹" + monthlyFee);
        monthlyFee = 1500.0;
        System.out.println("Monthly Fee: ₹" + monthlyFee);

        System.out.println("Locker Available: " + lockerAvailable);
        lockerAvailable = true;
        System.out.println("Locker Available: " + (lockerAvailable ? "Yes" : "No"));

        System.out.println("Facilities: " + facilities);
        facilities = "Weight Training, Zumba";
        System.out.println("Facilities: " + facilities);
    }
}
