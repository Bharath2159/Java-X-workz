package com.xworkz.Google.Google1;

public class GoogleUser {

   private String loginId;
   private String name;
   private String password;
   private long phoneNumber;
    private String confPwd;

    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getConfPwd() {
        return confPwd;
    }

    public void setConfPwd(String confPwd) {
        this.confPwd = confPwd;
    }
}
