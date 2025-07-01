class SwitchBoard {
    static int id;
    static String name;
    static String boardType;
    static String Brand;
    static String switchOne;
    static String type;
    static String socket;
    static String material;
    static String color;
    static int warrantyYears;
    static boolean isModular;
    static int noOfSwitches;
    static String voltageSupport;
    static double price;
    static boolean isSurgeProtected;

    public static void main(String board[]) {
        id = 1;
        System.out.println("Switch number: " + id);

        name = "ABC";
        System.out.println("Name: " + name);

        boardType = "A";
        System.out.println("Board Type: " + boardType);

        Brand = "legrand";
        System.out.println("Brand: " + Brand);

        switchOne = "smart switch";
        System.out.println("Switch: " + switchOne);

        type = "circuit control";
        System.out.println("Type: " + type);

        socket = "Five";
        System.out.println("Num of sockets: " + socket);

        material = "Polycarbonate";
        System.out.println("Material: " + material);

        color = "White";
        System.out.println("Color: " + color);

        warrantyYears = 5;
        System.out.println("Warranty (years): " + warrantyYears);

        isModular = true;
        System.out.println("Is Modular: " + (isModular ? "Yes" : "No"));

        noOfSwitches = 6;
        System.out.println("Number of Switches: " + noOfSwitches);

        voltageSupport = "110V - 240V";
        System.out.println("Voltage Support: " + voltageSupport);

        price = 799.99;
        System.out.println("Price: ₹" + price);

        isSurgeProtected = true;
        System.out.println("Surge Protected: " + (isSurgeProtected ? "Yes" : "No"));
    }
}
