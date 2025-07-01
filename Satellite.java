class Court {
    static int noOfEmp;
    static String address;
    static int courtId;
    static String name;
    static String courtOne;
    static String courtTwo;
    static String courtThree;
    static String courtFour;
    static String courtFive;
    static String courtSix;
    static String chiefJusticeName;
    static int establishedYear;
    static String jurisdictionArea;
    static String courtType;
    static boolean isOperational;
    static int noOfCasesPerDay;
    static String contactNumber;
    static String email;

    public static void main(String args[]) {

        System.out.println("Number of Employees: " + noOfEmp);
        noOfEmp = 40;
        System.out.println("Number of Employees: " + noOfEmp);

        System.out.println("Address of Court: " + address);
        address = "bengaluru";
        System.out.println("Address of Court: " + address);

        System.out.println("Court ID: " + courtId);
        courtId = 23;
        System.out.println("Court ID: " + courtId);

        System.out.println("Name of Court: " + name);
        name = "District court";
        System.out.println("Name of Court: " + name);

        System.out.println("1st Court: " + courtOne);
        courtOne = "high court";
        System.out.println("1st Court: " + courtOne);

        System.out.println("2nd Court: " + courtTwo);
        courtTwo = "attara kacheri";
        System.out.println("2nd Court: " + courtTwo);

        System.out.println("3rd Court: " + courtThree);
        courtThree = "city civil court";
        System.out.println("3rd Court: " + courtThree);

        System.out.println("4th Court: " + courtFour);
        courtFour = "family court";
        System.out.println("4th Court: " + courtFour);

        System.out.println("5th Court: " + courtFive);
        courtFive = "commercial court";
        System.out.println("5th Court: " + courtFive);

        System.out.println("6th Court: " + courtSix);
        courtSix = "small causes court";
        System.out.println("6th Court: " + courtSix);

        System.out.println("Chief Justice: " + chiefJusticeName);
        chiefJusticeName = "Justice Ram Prasad";
        System.out.println("Chief Justice: " + chiefJusticeName);

        System.out.println("Established Year: " + establishedYear);
        establishedYear = 1950;
        System.out.println("Established Year: " + establishedYear);

        System.out.println("Jurisdiction Area: " + jurisdictionArea);
        jurisdictionArea = "Bengaluru Urban";
        System.out.println("Jurisdiction Area: " + jurisdictionArea);

        System.out.println("Court Type: " + courtType);
        courtType = "District";
        System.out.println("Court Type: " + courtType);

        System.out.println("Is Operational: " + isOperational);
        isOperational = true;
        System.out.println("Is Operational: " + (isOperational ? "Yes" : "No"));

        System.out.println("Average Cases Per Day: " + noOfCasesPerDay);
        noOfCasesPerDay = 150;
        System.out.println("Average Cases Per Day: " + noOfCasesPerDay);

        System.out.println("Contact Number: " + contactNumber);
        contactNumber = "080-12345678";
        System.out.println("Contact Number: " + contactNumber);

        System.out.println("Email: " + email);
        email = "districtcourt@ka.gov.in";
        System.out.println("Email: " + email);
    }
}
