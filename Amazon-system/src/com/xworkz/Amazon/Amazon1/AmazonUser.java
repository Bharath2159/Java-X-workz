package com.xworkz.Amazon.Amazon1;

public class AmazonUser {
    private String loginId;
    private String password;
    private String cnfPwd;
    private long phoneNumber;
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public String getCnfPwd(){
        return cnfPwd;
    }

    public void setCnfPwd(String cnfPwd) {
        this.cnfPwd = cnfPwd;
    }
    public long getPhoneNumber(){
        return phoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
