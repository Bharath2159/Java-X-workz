class Apartment {

    static String name;
    static String location;
    static int totalFlats;
    static int floors;
    static boolean hasLift;
    static boolean parkingAvailable;
    static boolean securityAvailable;
    static boolean cctvAvailable;
    static String builderName;
    static boolean gymAvailable;
    static boolean swimmingPool;
    static String apartmentType;
    static boolean solarPower;
    static boolean childrenPlayArea;
    static boolean waterSupply24x7;
    static boolean intercomFacility;
    static String maintenanceCompany;
    static int constructionYear;
    static String apartmentId;
    static boolean petFriendly;

    public static void main(String[] ar) {

        name = "Sunrise Residency";
        System.out.println("Apartment Name: " + name);

        location = "Pune";
        System.out.println("Location: " + location);

        totalFlats = 120;
        System.out.println("Total Flats: " + totalFlats);

        floors = 10;
        System.out.println("Number of Floors: " + floors);

        hasLift = true;
        System.out.println("Lift Available: " + (hasLift ? "Yes" : "No"));

        parkingAvailable = true;
        System.out.println("Parking Available: " + (parkingAvailable ? "Yes" : "No"));

        securityAvailable = true;
        System.out.println("Security Available: " + (securityAvailable ? "Yes" : "No"));

        cctvAvailable = true;
        System.out.println("CCTV Available: " + (cctvAvailable ? "Yes" : "No"));

        builderName = "ABC Constructions";
        System.out.println("Builder: " + builderName);

        gymAvailable = true;
        System.out.println("Gym: " + (gymAvailable ? "Yes" : "No"));

        swimmingPool = true;
        System.out.println("Swimming Pool: " + (swimmingPool ? "Yes" : "No"));

        apartmentType = "2BHK";
        System.out.println("Type: " + apartmentType);

        solarPower = true;
        System.out.println("Solar Power: " + (solarPower ? "Yes" : "No"));

        childrenPlayArea = true;
        System.out.println("Children's Play Area: " + (childrenPlayArea ? "Yes" : "No"));

        waterSupply24x7 = true;
        System.out.println("24x7 Water Supply: " + (waterSupply24x7 ? "Yes" : "No"));

        intercomFacility = true;
        System.out.println("Intercom Facility: " + (intercomFacility ? "Yes" : "No"));

        maintenanceCompany = "XYZ Maintainers";
        System.out.println("Maintenance By: " + maintenanceCompany);

        constructionYear = 2018;
        System.out.println("Year Built: " + constructionYear);

        apartmentId = "SR-BlockA-101";
        System.out.println("Apartment ID: " + apartmentId);

        petFriendly = true;
        System.out.println("Pet Friendly: " + (petFriendly ? "Yes" : "No"));
    }
}
