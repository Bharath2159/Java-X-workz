package com.xworkz.Google.Google2;

import com.xworkz.Google.Google1.GoogleUser;

public class GoogleBackend {

    GoogleUser googleUser;

    public  boolean getUserDetails(GoogleUser googleUser){

        boolean isLoginIdValid=false;
        boolean isNameValid=false;
        boolean isPasswordValid =false;
        boolean isPhoneNumberValid=false;
        boolean isCnfPwdValid=false;
        boolean isUserValid=false;

        if(googleUser.getLoginId()!=null){
            isLoginIdValid=true;
        }else {
            System.out.println("enter valid data");
        }

        if(googleUser.getName()!=null){
            isNameValid=true;
        }else {
            System.out.println("not valid data");
        }
        if(googleUser.getPassword()!=null){
            isPasswordValid=true;
        }else {
            System.out.println("enter valid data");
        }
        if(googleUser.getPhoneNumber()!=0){
            isPhoneNumberValid=true;
        }
        else {
            System.out.println("enter valid data");
        }
        if(googleUser.getConfPwd()!=null){
            isCnfPwdValid=true;
        }else {
            System.out.println("enter valid data");
        }
        if(googleUser.getPassword()==googleUser.getConfPwd()) {

            if (isNameValid && isLoginIdValid && isPasswordValid && isCnfPwdValid && isPhoneNumberValid) {
                System.out.println("user is valid");
                isUserValid = true;
                this.googleUser = googleUser;
            } else {
                System.out.println("user is not valid");
            }
        }
        else {
                System.out.println("password is not matching");
            }

return  isUserValid;

    }



}
