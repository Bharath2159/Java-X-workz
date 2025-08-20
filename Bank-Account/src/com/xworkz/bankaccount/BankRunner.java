package com.xworkz.bankaccount;

import com.xworkz.bankaccount.Account.Account;
import com.xworkz.bankaccount.AccountValidation.ValidateAccount;

public class BankRunner {

    public static void main(String[] args) {

        Account account=new Account();
        account.setAddress("");
        account.setAge(17);
        account.setDob("10-09-2003");
        account.setEmail("vinayak@gmail.com");
        account.setName("vinayak");
        account.setlName("hiremath");
        account.setAdhaarNumber("34244677");
        account.setPanNumber("HOU PM7676Q");
        account.setBalance(1000);

        ValidateAccount validateAccount=new ValidateAccount();
        validateAccount.validateAccount(account);

        Account account1 =new Account();
        account1.setAddress("mangaluru");
        account1.setAge(22);
        account1.setDob("10-09-2003");
        account1.setEmail("vinayak@gmail.com");
        account1.setName("darshi");
        account1.setlName("hiremath");
        account1.setAdhaarNumber("34244677");
        account1.setPanNumber("HOUPM7676Q");
        account1.setBalance(2000);

        ValidateAccount validateAccount1=new ValidateAccount();
        validateAccount1.validateAccount(account1);

    }


}
