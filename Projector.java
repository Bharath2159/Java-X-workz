class Projector {

    static int id;
    static String Brand;
    static int price;
    static String type;
    static String resolution;
    static int lumens;
    static double weightKg;
    static boolean supportsWifi;
    static boolean supportsBluetooth;
    static String portTypes;
    static int warrantyYears;
    static boolean isPortable;
    static String screenSizeRange;
    static int powerConsumptionW;
    static int lampLifeHours;
    static boolean is4KSupported;
    static double throwDistanceMeters;
    static String keystoneCorrection;
    static boolean remoteIncluded;
    static String coolingType;

    public static void main(String proj[]) {

        System.out.println("ID number: " + id);
        id = 2;
        System.out.println("ID number: " + id);

        System.out.println("Brand: " + Brand);
        Brand = "ABC";
        System.out.println("Brand: " + Brand);

        System.out.println("Price: ₹" + price);
        price = 249;
        System.out.println("Price: ₹" + price);

        System.out.println("Type: " + type);
        type = "A+";
        System.out.println("Type: " + type);

        System.out.println("Resolution: " + resolution);
        resolution = "1920x1080";
        System.out.println("Resolution: " + resolution);

        System.out.println("Brightness (Lumens): " + lumens);
        lumens = 4500;
        System.out.println("Brightness (Lumens): " + lumens);

        System.out.println("Weight (kg): " + weightKg);
        weightKg = 2.5;
        System.out.println("Weight (kg): " + weightKg);

        System.out.println("Wi-Fi Support: " + supportsWifi);
        supportsWifi = true;
        System.out.println("Wi-Fi Support: " + (supportsWifi ? "Yes" : "No"));

        System.out.println("Bluetooth Support: " + supportsBluetooth);
        supportsBluetooth = true;
        System.out.println("Bluetooth Support: " + (supportsBluetooth ? "Yes" : "No"));

        System.out.println("Available Ports: " + portTypes);
        portTypes = "HDMI, USB, VGA";
        System.out.println("Available Ports: " + portTypes);

        System.out.println("Warranty (years): " + warrantyYears);
        warrantyYears = 2;
        System.out.println("Warranty (years): " + warrantyYears);

        System.out.println("Is Portable: " + isPortable);
        isPortable = true;
        System.out.println("Is Portable: " + (isPortable ? "Yes" : "No"));

        System.out.println("Screen Size Range: " + screenSizeRange);
        screenSizeRange = "40 - 200 inches";
        System.out.println("Screen Size Range: " + screenSizeRange);

				System.out.println("Power Consumption: " + powerConsumptionW + "W");
				powerConsumptionW = 150;
        System.out.println("Power Consumption: " + powerConsumptionW + "W");

        System.out.println("Lamp Life: " + lampLifeHours + " hours");
			lampLifeHours = 50000;
        System.out.println("Lamp Life: " + lampLifeHours + " hours");

        System.out.println("4K Support: " + is4KSupported);
        is4KSupported = false;
        System.out.println("4K Support: " + (is4KSupported ? "Yes" : "No"));

        System.out.println("Throw Distance: " + throwDistanceMeters + " meters");
				throwDistanceMeters = 1.2;
        System.out.println("Throw Distance: " + throwDistanceMeters + " meters");

        System.out.println("Keystone Correction: " + keystoneCorrection);
     keystoneCorrection = "Vertical ±15°";
	System.out.println("Keystone Correction: " + keystoneCorrection);

        System.out.println("Remote Included: " + remoteIncluded);
        remoteIncluded = true;
        System.out.println("Remote Included: " + (remoteIncluded ? "Yes" : "No"));

        System.out.println("Cooling Type: " + coolingType);
        coolingType = "Dual Fan Cooling";
        System.out.println("Cooling Type: " + coolingType);
    }
}
