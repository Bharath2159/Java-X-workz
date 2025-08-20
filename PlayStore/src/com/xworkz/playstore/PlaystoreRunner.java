package com.xworkz.playstore;

import com.xworkz.playstore.App.Application;
import com.xworkz.playstore.Playstore.PlayStore;

public class PlaystoreRunner {
    public static void main(String[] args) {

        Application application=new Application();
        application.setApplicationId(1);
        application.setApplicationName("Instagram");
        application.setApplicationSize("23mb");
        application.setDownloads(12000000);
        application.setVersion(6.0);
        application.setUpdatesOn("09-04-2007");
        application.setPublishedBy("meta");

        PlayStore playStore=new PlayStore();


        boolean result=playStore.addApplication(application);

        if(result){
            playStore.getPrintingDetails();
        }
    }
}
