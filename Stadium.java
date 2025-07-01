class Stadium {

    static String name;
    static String location;
    static int capacity;
    static String surfaceType;
    static boolean hasFloodLights;
    static boolean hasRoof;
    static boolean isIndoor;
    static String primarySport;
    static String establishedYear;
    static String homeTeam;
    static int parkingSlots;
    static boolean vipSeating;
    static boolean mediaBox;
    static boolean scoreboardAvailable;
    static boolean lockerRooms;
    static String managementAuthority;
    static int numberOfEntrances;
    static boolean emergencyExits;
    static boolean foodCourts;
    static boolean publicTransportAccessible;

    public static void main(String[] ar) {

        System.out.println("Stadium Name: " + name);
        name = "National Sports Arena";
        System.out.println("Stadium Name: " + name);

        System.out.println("Location: " + location);
        location = "Mumbai";
        System.out.println("Location: " + location);

        System.out.println("Capacity: " + capacity);
        capacity = 55000;
        System.out.println("Capacity: " + capacity);

        System.out.println("Surface Type: " + surfaceType);
        surfaceType = "Grass";
        System.out.println("Surface Type: " + surfaceType);

        System.out.println("Flood Lights: " + hasFloodLights);
        hasFloodLights = true;
        System.out.println("Flood Lights: " + (hasFloodLights ? "Yes" : "No"));

        System.out.println("Roof Available: " + hasRoof);
        hasRoof = false;
        System.out.println("Roof Available: " + (hasRoof ? "Yes" : "No"));

        System.out.println("Indoor Stadium: " + isIndoor);
        isIndoor = false;
        System.out.println("Indoor Stadium: " + (isIndoor ? "Yes" : "No"));

        System.out.println("Primary Sport: " + primarySport);
        primarySport = "Cricket";
        System.out.println("Primary Sport: " + primarySport);

        System.out.println("Established Year: " + establishedYear);
        establishedYear = "2001";
        System.out.println("Established Year: " + establishedYear);

        System.out.println("Home Team: " + homeTeam);
        homeTeam = "Mumbai Titans";
        System.out.println("Home Team: " + homeTeam);

        System.out.println("Parking Slots: " + parkingSlots);
        parkingSlots = 2000;
        System.out.println("Parking Slots: " + parkingSlots);

        System.out.println("VIP Seating: " + vipSeating);
        vipSeating = true;
        System.out.println("VIP Seating: " + (vipSeating ? "Yes" : "No"));

        System.out.println("Media Box: " + mediaBox);
        mediaBox = true;
        System.out.println("Media Box: " + (mediaBox ? "Yes" : "No"));

        System.out.println("Scoreboard: " + scoreboardAvailable);
        scoreboardAvailable = true;
        System.out.println("Scoreboard: " + (scoreboardAvailable ? "Yes" : "No"));

        System.out.println("Locker Rooms: " + lockerRooms);
        lockerRooms = true;
        System.out.println("Locker Rooms: " + (lockerRooms ? "Yes" : "No"));

        System.out.println("Management Authority: " + managementAuthority);
        managementAuthority = "BCCI";
        System.out.println("Managed By: " + managementAuthority);

        System.out.println("Entrances: " + numberOfEntrances);
        numberOfEntrances = 12;
        System.out.println("Entrances: " + numberOfEntrances);

        System.out.println("Emergency Exits: " + emergencyExits);
        emergencyExits = true;
        System.out.println("Emergency Exits: " + (emergencyExits ? "Yes" : "No"));

        System.out.println("Food Courts: " + foodCourts);
        foodCourts = true;
        System.out.println("Food Courts: " + (foodCourts ? "Yes" : "No"));

        System.out.println("Public Transport Access: " + publicTransportAccessible);
        publicTransportAccessible = true;
        System.out.println("Public Transport Access: " + (publicTransportAccessible ? "Yes" : "No"));
    }
}
