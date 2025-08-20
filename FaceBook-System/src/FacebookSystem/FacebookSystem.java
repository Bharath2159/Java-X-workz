package FacebookSystem;

import Facebook1.FacebookOne;

public class FacebookSystem {

    FacebookOne facebookOne;

    public boolean userLogin(FacebookOne facebookOne){

        boolean isLoginValid=false;
        boolean isPasswordVaild=false;
        boolean isPhoneNumValid=false;
        boolean isUserValid=false;

        if(facebookOne.getLoginId()!=null){
            isLoginValid=true;
        }else {
            System.out.println("not valid");
        }

        if(facebookOne.getPassword()!=null){
            isPasswordVaild=true;
        }else{
            System.out.println("not valid");
        }
        if(facebookOne.getPhoneNumber()!=0){
            isPhoneNumValid=true;
        }else {
            System.out.println("not valid");
        }

        if(isLoginValid&&isPasswordVaild&&isPhoneNumValid){
            System.out.println(("user is valid"));
            isUserValid=true;
            this.facebookOne=facebookOne;
        }else {
            System.out.println("not valid");
        }
        return isUserValid;
    }

}
