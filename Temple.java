class Temple {
    static String security;
    static int noOfTemples;
    static String profit;
    static String parking;
    static String location;
    static String mainDeity;
    static String timings;
    static String specialDays;
    static String entryFee;
    static boolean hasCanteen;
    static boolean hasAccommodation;
    static int annualVisitors;
    static int templeId;
    static String famousFor;
    static int yearBuilt;
    static double areaInAcres;
    static String trustName;
    static int dailyVisitors;
    static boolean hasOnlineDarshan;
    static boolean hasDonationPortal;

    public static void main(String temp[]) {
        System.out.println("Security in temple: " + security);
        security = "A+";
        System.out.println("Security in temple: " + security);

        System.out.println("Number of temples: " + noOfTemples);
        noOfTemples = 23456;
        System.out.println("Number of temples: " + noOfTemples);

        System.out.println("Profit availability: " + profit);
        profit = "prasada+blessings";
        System.out.println("Profit availability: " + profit);

        System.out.println("Parking availability: " + parking);
        parking = "bike+car";
        System.out.println("Parking availability: " + parking);

        System.out.println("Temple Location: " + location);
        location = "Tirupati, Andhra Pradesh";
        System.out.println("Temple Location: " + location);

        System.out.println("Main Deity: " + mainDeity);
        mainDeity = "Lord Venkateshwara";
        System.out.println("Main Deity: " + mainDeity);

        System.out.println("Temple Timings: " + timings);
        timings = "5:00 AM - 9:00 PM";
        System.out.println("Temple Timings: " + timings);

        System.out.println("Special Days: " + specialDays);
        specialDays = "Vaikunta Ekadasi, Brahmotsavam";
        System.out.println("Special Days: " + specialDays);

        System.out.println("Entry Fee: " + entryFee);
        entryFee = "Free (Special Entry: ₹300)";
        System.out.println("Entry Fee: " + entryFee);

        System.out.println("Canteen Available: " + hasCanteen);
        hasCanteen = true;
        System.out.println("Canteen Available: " + (hasCanteen ? "Yes" : "No"));

        System.out.println("Accommodation Available: " + hasAccommodation);
        hasAccommodation = true;
        System.out.println("Accommodation Available: " + (hasAccommodation ? "Yes" : "No"));

        System.out.println("Annual Visitors: " + annualVisitors);
        annualVisitors = 25000000;
        System.out.println("Annual Visitors: " + annualVisitors);

        System.out.println("Temple ID: " + templeId);
        templeId = 101;
        System.out.println("Temple ID: " + templeId);

        System.out.println("Famous For: " + famousFor);
        famousFor = "World's richest temple";
        System.out.println("Famous For: " + famousFor);

        System.out.println("Year Built: " + yearBuilt);
        yearBuilt = 300;
        System.out.println("Year Built: " + yearBuilt + " AD");

        System.out.println("Temple Area: " + areaInAcres);
        areaInAcres = 26.3;
        System.out.println("Temple Area: " + areaInAcres + " acres");

        System.out.println("Temple Trust: " + trustName);
        trustName = "Tirumala Tirupati Devasthanams (TTD)";
        System.out.println("Temple Trust: " + trustName);

        System.out.println("Daily Visitors: " + dailyVisitors);
        dailyVisitors = 70000;
        System.out.println("Daily Visitors: " + dailyVisitors);

        System.out.println("Online Darshan Available: " + hasOnlineDarshan);
        hasOnlineDarshan = true;
        System.out.println("Online Darshan Available: " + (hasOnlineDarshan ? "Yes" : "No"));

        System.out.println("Online Donation Portal: " + hasDonationPortal);
        hasDonationPortal = true;
        System.out.println("Online Donation Portal: " + (hasDonationPortal ? "Yes" : "No"));
    }
}
