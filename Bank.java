class Bank {
    static long accNo;
    static String name;
    static int refNo;
    static String addressOfBank;
    static String addressOfHolder;
    static double balance;
    static String phoneNumber;
    static String email;
    static String ifscCode;
    static String accountType;
    static int branchCode;
    static boolean isActive;
    static String aadhaarNumber;
    static String panCardNumber;
    static String dob;
    static String gender;
    static String nationality;
    static String accountOpeningDate;
    static String nomineeName;
    static String accountStatus;
    static double minBalanceRequired;

    public static void main(String bank[]) {
        System.out.println("Account Number: " + accNo);
        accNo = 35860672738L;
        System.out.println("Account Number: " + accNo);

        System.out.println("Name of the Account Holder: " + name);
        name = "Bharath";
        System.out.println("Name of the Account Holder: " + name);

        System.out.println("Reference Number: " + refNo);
        refNo = 12345678;
        System.out.println("Reference Number: " + refNo);

        System.out.println("Address of Bank: " + addressOfBank);
        addressOfBank = "Bagalkot";
        System.out.println("Address of Bank: " + addressOfBank);

        System.out.println("Address of Account Holder: " + addressOfHolder);
        addressOfHolder = "Bagalkot";
        System.out.println("Address of Account Holder: " + addressOfHolder);

        System.out.println("Balance: ₹" + balance);
        balance = 1000.0;
        System.out.println("Balance: ₹" + balance);

        System.out.println("Phone Number: " + phoneNumber);
        phoneNumber = "9876555633";
        System.out.println("Phone Number: " + phoneNumber);

        System.out.println("Email: " + email);
        email = "bharath@example.com";
        System.out.println("Email: " + email);

        System.out.println("IFSC Code: " + ifscCode);
        ifscCode = "BKID0001234";
        System.out.println("IFSC Code: " + ifscCode);

        System.out.println("Account Type: " + accountType);
        accountType = "Savings";
        System.out.println("Account Type: " + accountType);

        System.out.println("Branch Code: " + branchCode);
        branchCode = 1101;
        System.out.println("Branch Code: " + branchCode);

        System.out.println("Account Active: " + isActive);
        isActive = true;
        System.out.println("Account Active: " + (isActive ? "Yes" : "No"));

        System.out.println("Aadhaar Number: " + aadhaarNumber);
        aadhaarNumber = "1234-5678-9012";
        System.out.println("Aadhaar Number: " + aadhaarNumber);

        System.out.println("PAN Card Number: " + panCardNumber);
        panCardNumber = "ABCDE1234F";
        System.out.println("PAN Card Number: " + panCardNumber);

        System.out.println("Date of Birth: " + dob);
        dob = "10-10-1995";
        System.out.println("Date of Birth: " + dob);

        System.out.println("Gender: " + gender);
        gender = "Male";
        System.out.println("Gender: " + gender);

        System.out.println("Nationality: " + nationality);
        nationality = "Indian";
        System.out.println("Nationality: " + nationality);

        System.out.println("Account Opening Date: " + accountOpeningDate);
        accountOpeningDate = "01-01-2020";
        System.out.println("Account Opening Date: " + accountOpeningDate);

        System.out.println("Nominee Name: " + nomineeName);
        nomineeName = "Kiran";
        System.out.println("Nominee Name: " + nomineeName);

        System.out.println("Account Status: " + accountStatus);
        accountStatus = "Active";
        System.out.println("Account Status: " + accountStatus);

        System.out.println("Minimum Balance Required: ₹" + minBalanceRequired);
        minBalanceRequired = 500.0;
        System.out.println("Minimum Balance Required: ₹" + minBalanceRequired);
    }
}
