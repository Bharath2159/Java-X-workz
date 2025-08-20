import Passport.seva.PassportSeva;
import Passport.user.PassportOne;

public class PassportRunner {
    public static void main(String[] args) {
        PassportOne passportOne=new PassportOne();
        passportOne.setCpvLocation("mangaluru");
        passportOne.setPassportOffice("bengaluru");
        passportOne.setName("vinayak");
        passportOne.setSurName("hiremath");
        passportOne.setEmailId("vinayak@123gmai.com");
        passportOne.setAddress("bagalkot");
        passportOne.setDob("12-04-2002");
        passportOne.setLoginId("vinayak@123g  mai.com");
        passportOne.setHintQuestion("enter your city");


        PassportSeva passportSeva=new PassportSeva();

        //seva depend on passport to create passport user
        passportSeva.createPassportUser(passportOne);

        System.out.println("cpv location is "+passportOne.cpvLocation);
        System.out.println("passport office "+passportOne.passportOffice);
        System.out.println(("name "+passportOne.name));
        System.out.println("surname is "+passportOne.surName);
        System.out.println("email id "+passportOne.getEmailId());
        System.out.println("address:-"+passportOne.getAddress());






    }
}
