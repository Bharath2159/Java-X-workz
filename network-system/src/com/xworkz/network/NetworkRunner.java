package com.xworkz.network;

import com.xworkz.network.Airtel.AirtelNetwork;
import com.xworkz.network.BSNL.BsnlNetwork;
import com.xworkz.network.Vi.ViNetwork;
import com.xworkz.network.jio.JioNetwork;

public class NetworkRunner {

    public static void main(String[] args) {
        AirtelNetwork airtelNetwork=new AirtelNetwork();
        airtelNetwork.id=1;
        airtelNetwork.name="airtel";
        airtelNetwork.location="bengaluru";
        System.out.println("id of airtel "+airtelNetwork.id);
        System.out.println("name of network is "+airtelNetwork.name);
        System.out.println("location of network is "+airtelNetwork.location);

        JioNetwork jioNetwork=new JioNetwork();
        jioNetwork.id=2;
        jioNetwork.name="Jio";
        jioNetwork.location="Mumbai";
        jioNetwork.networkRange="12mbps";
        System.out.println("id of network is "+jioNetwork.id);
        System.out.println("name of the network is "+jioNetwork.name);
        System.out.println("location is :"+jioNetwork.location);
        System.out.println("network range will be:"+jioNetwork.networkRange);

        ViNetwork viNetwork=new ViNetwork();
        viNetwork.id=3;
        viNetwork.name="Vi";
        viNetwork.location="Hyderabad";
        viNetwork.networkRange="23mbps";

        System.out.println("id of network is "+viNetwork.id);
        System.out.println("name of the network is "+viNetwork.name);
        System.out.println("location is :"+viNetwork.location);
        System.out.println("network range will be:"+viNetwork.networkRange);

        BsnlNetwork bsnlNetwork=new BsnlNetwork();
        bsnlNetwork.id=4;
        bsnlNetwork.name="BSNL";
        bsnlNetwork.location="chennai";
        bsnlNetwork.networkRange="30mbps";

        System.out.println("id of network is "+bsnlNetwork.id);
        System.out.println("name of the network is "+bsnlNetwork.name);
        System.out.println("location is :"+bsnlNetwork.location);
        System.out.println("network range will be:"+bsnlNetwork.networkRange);

    }
}
