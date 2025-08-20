import Facebook1.FacebookOne;
import FacebookSystem.FacebookSystem;

public class FacebookRunner {
    public static void main(String[] args) {
        FacebookOne facebookOne=new FacebookOne();
        facebookOne.setLoginId("vinayak");
        facebookOne.setPassword("98887789");
        facebookOne.setPhoneNumber(387847L);

         FacebookSystem facebookSystem=new FacebookSystem();
         facebookSystem.userLogin(facebookOne);

        System.out.println("login id is "+facebookOne.getLoginId());
        System.out.println("password is "+facebookOne.getPassword());
        System.out.println("phone number:"+facebookOne.getPhoneNumber());


    }
}
