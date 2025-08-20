package com.xworkz.playstore.Playstore;

import com.xworkz.playstore.App.Application;
import com.xworkz.playstore.Validator.AppValidator;

public class PlayStore {

    Application application;
    public  boolean addApplication(Application application) {
        boolean isApplicationAdded=false;
        AppValidator appValidator = new AppValidator();

        boolean isAppValidator = appValidator.appValidation(application);

        if (isAppValidator){
            this.application=application;
            isApplicationAdded=true;

            }else {
            System.out.println("application is not valid");
        }


    return  isApplicationAdded;
    }

    public void getPrintingDetails(){
        System.out.println("application id :"+application.getApplicationId());
        System.out.println("application name:"+application.getApplicationName());
        System.out.println("application size:"+application.getApplicationSize());
        System.out.println("application version:"+application.getVersion());
        System.out.println("application downloads:"+application.getDownloads());
        System.out.println("application updated on"+application.getUpdatesOn());
        System.out.println("application published by "+application.getPublishedBy());

    }



}
