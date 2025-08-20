package com.xworkz.Google;

import com.xworkz.Google.Google1.GoogleUser;
import com.xworkz.Google.Google2.GoogleBackend;

public class GoogleRunner {

    public static void main(String[] args) {
        GoogleUser googleUser=new GoogleUser();
        googleUser.setLoginId("kruhik@123");
        googleUser.setName("kruthik");
        googleUser.setPassword("kruthik@123");
        googleUser.setPhoneNumber(89766569L);
        googleUser.setConfPwd("kruthik@123");

        GoogleBackend googleBackend=new GoogleBackend();
        boolean result=googleBackend.getUserDetails(googleUser);

        if(result){
            System.out.println("login Id of a user "+googleUser.getLoginId());
            System.out.println("name of user "+googleUser.getName());
            System.out.println("password:"+googleUser.getPassword());
            System.out.println("phone number is:"+googleUser.getPhoneNumber());
            System.out.println("confirm password is;"+googleUser.getConfPwd());
        }else {
            System.out.println("invalid credentials");
        }
    }

}
