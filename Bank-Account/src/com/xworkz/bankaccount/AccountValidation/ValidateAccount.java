package com.xworkz.bankaccount.AccountValidation;

import com.xworkz.bankaccount.Account.Account;

public class ValidateAccount {

    Account account =new Account();

    public void validateAccount(Account account){
        boolean isAgeValid=false;
        boolean isNameValid=false;
        boolean isLnameValid=false;
        boolean isAddressValid=false;
        boolean isDobVaild=false;
        boolean isAdhaarNumberValid=false;
        boolean isEmailValid=false;
        boolean isPanNumberValid=false;

        boolean isAccountValid=false;

        if(account.getAge()!=0){
            isAgeValid=true;
        }else {
            System.out.println("not valid");
        }

        if(account.getName()!=null){
            isNameValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if(account.getlName()!=null){
            isLnameValid=true;
        }else {
            System.out.println("not valid");

        }
        if(account.getAddress()!=null){
            isAddressValid=true;
        }else {
            System.out.println("not valid");
        }

        if(account.getDob()!=null){
            isDobVaild=true;
        }else {
            System.out.println("not valid");

        }

        if(account.getAdhaarNumber()!=null){
            isAdhaarNumberValid=true;

        }else {
            System.out.println("not valid");

        }

        if(account.getEmail()!=null){
            isEmailValid=true;
        }else {
            System.out.println("not valid");

        }

        if(account.getPanNumber()!=null){
            isPanNumberValid=true;
        }else {
            System.out.println("not valid");

        }

        if(isAddressValid && isAgeValid && isLnameValid && isEmailValid && isNameValid && isAdhaarNumberValid && isDobVaild && isPanNumberValid){
            System.out.println("account is valid");
            isAccountValid=true;
        }else {
            System.out.println("enter input ");
        }
if(isAccountValid) {
    if (account.getAge() < 18) {

        //child account
        System.out.println("child account");
        System.out.println("name:" + account.getName() + " " + account.getlName());
        System.out.println("address:" + account.getAddress());
        System.out.println("Email:" + account.getEmail());
        System.out.println("DOB:" + account.getDob());
        System.out.println("Adhaar number:" + account.getAdhaarNumber());
        System.out.println("Pan number:" + account.getPanNumber());
        System.out.println("balance:"+account.getBalance());
        System.out.println("");


    } else {

        //adult account

        System.out.println("adult account");
        System.out.println("name:" + account.getName() + " " + account.getlName());
        System.out.println("address:" + account.getAddress());
        System.out.println("Email:" + account.getEmail());
        System.out.println("DOB:" + account.getDob());
        System.out.println("Adhaar number:" + account.getAdhaarNumber());
        System.out.println("Pan number:" + account.getPanNumber());
        System.out.println("balance:"+account.getBalance());

    }
}else {
    System.out.println("account is not valid");
}




    }




}
