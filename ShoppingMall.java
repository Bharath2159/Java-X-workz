class ShoppingMall {

    static String name;
    static long mallContNO;
    static int noOfWorkers;
    static int noOfShops;
    static String location;
    static String district;
    static String state;
    static String martOne;
    static String shopOne;
    static String theatre;
    static float ratings;
    static int totalCustomers;
    static double amountSpent;
    static int noOfFloors;
    static boolean parkingAvailable;
    static String foodCourt;
    static boolean hasGamingZone;
    static String openingTime;
    static String closingTime;

    public static void main(String args[]) {

        System.out.println("Name of the mall is: " + name);
        name = "G.T Mall";
        System.out.println("Name of the mall is: " + name);

        System.out.println("Mall location: " + location + ", " + district + " " + state);
        location = "Magadi Road";
        district = "Bengaluru";
        state = "Karnataka";
        System.out.println("Mall location: " + location + ", " + district + " " + state);

        System.out.println("Number of workers: " + noOfWorkers);
        noOfWorkers = 178;
        System.out.println("Number of workers: " + noOfWorkers);

        System.out.println("Number of shops: " + noOfShops);
        noOfShops = 34;
        System.out.println("Number of shops: " + noOfShops);

        System.out.println("Contact number: " + mallContNO);
        mallContNO = 7433876909L;
        System.out.println("Contact number: " + mallContNO);

        System.out.println("Mart in underground floor: " + martOne);
        martOne = "DMart";
        System.out.println("Mart in underground floor: " + martOne);

        System.out.println("Shop in ground floor: " + shopOne);
        shopOne = "Zudio";
        System.out.println("Shop in ground floor: " + shopOne);

        System.out.println("Theatre: " + theatre);
        theatre = "PVR";
        System.out.println("Theatre: " + theatre);

        System.out.println("Ratings: " + ratings);
        ratings = 4.8f;
        System.out.println("Ratings: " + ratings);

        System.out.println("Total customers: " + totalCustomers);
        totalCustomers = 100;
        System.out.println("Total customers: " + totalCustomers);

        System.out.println("Amount spent: ₹" + amountSpent);
        amountSpent = 25000;
        System.out.println("Amount spent: ₹" + amountSpent);

        System.out.println("Number of floors: " + noOfFloors);
        noOfFloors = 5;
        System.out.println("Number of floors: " + noOfFloors);

        System.out.println("Parking available: " + parkingAvailable);
        parkingAvailable = true;
        System.out.println("Parking available: " + (parkingAvailable ? "Yes" : "No"));

        System.out.println("Food court: " + foodCourt);
        foodCourt = "SpiceHub";
        System.out.println("Food court: " + foodCourt);

        System.out.println("Gaming zone available: " + hasGamingZone);
        hasGamingZone = true;
        System.out.println("Gaming zone available: " + (hasGamingZone ? "Yes" : "No"));

        System.out.println("Opening time: " + openingTime);
        openingTime = "10:00 AM";
        System.out.println("Opening time: " + openingTime);

        System.out.println("Closing time: " + closingTime);
        closingTime = "10:00 PM";
        System.out.println("Closing time: " + closingTime);
    }
}
