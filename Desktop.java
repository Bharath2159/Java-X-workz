class Desktop {

    static String parts;
    static String brand;
    static int id;
    static String processorType;
    static int ramSize;
    static String storageType;
    static String graphicsCard;
    static double price;
    static String operatingSystem;
    static int usbPorts;
    static String powerSupply;
    static double screenSize;
    static int warrantyYears;
    static boolean isAvailable;

    public static void main(String[] args) {

        System.out.println("Parts: " + parts);
        parts = "Monitor, Keyboard, Mouse";
        System.out.println("Parts: " + parts);

        System.out.println("Brand: " + brand);
        brand = "Dell";
        System.out.println("Brand: " + brand);

        System.out.println("ID: " + id);
        id = 101;
        System.out.println("ID: " + id);

        System.out.println("Processor Type: " + processorType);
        processorType = "Intel Core i7";
        System.out.println("Processor Type: " + processorType);

        System.out.println("RAM Size: " + ramSize);
        ramSize = 16;
        System.out.println("RAM Size: " + ramSize + " GB");

        System.out.println("Storage Type: " + storageType);
        storageType = "512GB SSD";
        System.out.println("Storage Type: " + storageType);

        System.out.println("Graphics Card: " + graphicsCard);
        graphicsCard = "NVIDIA GTX 1650";
        System.out.println("Graphics Card: " + graphicsCard);

        System.out.println("Price: ₹" + price);
        price = 75000.0;
        System.out.println("Price: ₹" + price);

        System.out.println("Operating System: " + operatingSystem);
        operatingSystem = "Windows 11";
        System.out.println("Operating System: " + operatingSystem);

        System.out.println("USB Ports: " + usbPorts);
         usbPorts = 4;
        System.out.println("USB Ports: " + usbPorts);

        System.out.println("Power Supply: " + powerSupply);
         powerSupply = "500W PSU";
        System.out.println("Power Supply: " + powerSupply);

         System.out.println("Screen Size: " + screenSize);
         screenSize = 24.5;
        System.out.println("Screen Size: " + screenSize + " inches");

         System.out.println("Warranty Years: " + warrantyYears);
        warrantyYears = 2;
        System.out.println("Warranty Years: " + warrantyYears);

         System.out.println("Is Available: " + isAvailable);
         isAvailable = true;
        System.out.println("Is Available: " + (isAvailable ? "Yes" : "No"));
    }
}
