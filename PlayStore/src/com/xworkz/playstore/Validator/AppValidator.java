package com.xworkz.playstore.Validator;

import com.xworkz.playstore.App.Application;

public class AppValidator {

    Application application;

    public boolean appValidation(Application application){

        boolean isApplicationValid=false;

        boolean isAppIdValid=false;
        boolean isNameValid=false;
        boolean isSizeIsValid=false;
        boolean isVersionValid=false;
        boolean isDownloadsValid=false;
        boolean isUpdatedOnValid=false;
        boolean isPublisherValid=false;

        if(application.getApplicationId()!=0){
            isAppIdValid=true;
        }else {
            System.out.println("not valid");
        }

        if(application.getApplicationName()!=null && !application.getApplicationName().isEmpty()){
            isNameValid=true;
        }else {
            System.out.println("not valid");
        }

        if(application.getApplicationSize()!=null){
            isSizeIsValid=true;
        }else {
            System.out.println("not valid");
        }

        if(application.getVersion()!=0){
            isVersionValid=true;
        }else {
            System.out.println("not valid");
        }

        if(application.getDownloads()!=0){
            isDownloadsValid=true;
        }else {
            System.out.println("not valid");
        }

        if(application.getUpdatesOn()!=null){
            isUpdatedOnValid=true;
        }else {
            System.out.println("not valid");
        }

        if(application.getPublishedBy()!=null){
            isPublisherValid=true;
        }else {
            System.out.println("not valid");
        }

        if(isAppIdValid && isDownloadsValid  && isNameValid && isPublisherValid && isSizeIsValid && isUpdatedOnValid && isVersionValid){

            System.out.println("application is valid");
            isApplicationValid=true;

        }else {
            System.out.println("application is not valid");
        }



        return isApplicationValid;
    }


}
