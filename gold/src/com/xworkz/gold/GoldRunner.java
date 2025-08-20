package com.xworkz.gold;


import com.xworkz.gold.Gold1.GoldOne;
import com.xworkz.gold.Gold2.GoldTwo;

import java.sql.SQLOutput;

public class GoldRunner {

    public static void main(String[] args) {
        GoldOne goldOne=new GoldOne();
        goldOne.productId=1;
        goldOne.productName="24carret gold";
        goldOne.metal="gold";
        goldOne.price=1000;
        goldOne.gemstone="gold";

        System.out.println("gold id "+goldOne.productId);
        System.out.println("product name "+goldOne.productName);
        System.out.println("metal used is "+goldOne.metal);
        System.out.println("price of gold "+goldOne.price);

        GoldTwo goldTwo=new GoldTwo();

        goldTwo.setId(1);
        goldTwo.setProductName("kolar gold");

        System.out.println("gold id "+goldTwo.productId);
        System.out.println("product name "+goldTwo.productName);
        System.out.println("metal used is "+goldTwo.metal);
        System.out.println("price of gold "+goldTwo.price);

    }
}
