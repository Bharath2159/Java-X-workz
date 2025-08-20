package com.xworkz.Amazon.Amazon2;

import com.xworkz.Amazon.Amazon1.AmazonUser;
import com.xworkz.Amazon.AmazonProduct.Product;

public class AmazonBackend {
   AmazonUser amazonUser=new AmazonUser();
   Product product=new Product();


   public boolean validateProductDetails(Product product){
       boolean isProductValid=false;

       boolean isProductIdValid=false;
       boolean isProductNameValid=false;
       boolean isProductPriceValid=false;
       boolean isProductBrandValid=false;
       boolean isProductDescriptionValid=false;
       boolean isDiscountOnProductValid=false;

       if(product.getProductId()!=0){
           isProductIdValid=true;
       }else {
           System.out.println("not valid");
       }

       if(product.getProductName()!=null){
           isProductNameValid=true;
       }else System.out.println("not valid");

       if(product.getProductPrice()!=null){
           isProductPriceValid=true;
       }else System.out.println("not valid");

       if(product.getProductBrand()!=null){
           isProductBrandValid=true;
       }else System.out.println("not valid");

       if(product.getProductDescription()!=null){
           isProductDescriptionValid=true;
       }else System.out.println("not valid");

       if(product.getDiscountOnProduct()!=null){
           isDiscountOnProductValid=true;
       }else System.out.println("not valid");

       if(isDiscountOnProductValid && isProductBrandValid && isProductDescriptionValid && isProductNameValid && isProductPriceValid  && isProductIdValid){
           isProductValid=true;
       }else System.out.println("not valid user");


       return  isProductValid;
   }

   public boolean getUserDetails(AmazonUser amazonUser){

       boolean isLoginIdValid=false;
       boolean isPasswordIsValid=false;
       boolean isCnfPwdIsValid=false;
       boolean isPhoneNumberValid=false;
       boolean isAgeValid = false;
       boolean isUserValid=false;
        boolean isPwdValid=false;
       if(amazonUser.getLoginId()!=null){
           isLoginIdValid=true;
       }else {
           System.out.println("login id should not be null");
       }
       if(amazonUser.getPassword()!=null){
           isPasswordIsValid=true;

       }else {
           System.out.println("enter valid data");
       }
       if(amazonUser.getCnfPwd()!=null){
           isCnfPwdIsValid=true;

       }else {
           System.out.println("password is not matching");
       }
       if(amazonUser.getPhoneNumber()!=0){
           isPhoneNumberValid=true;
       }else {
           System.out.println("enter valid data");
       }

       if(amazonUser.getAge()>9) {

           isAgeValid = true;
       }else {
           System.out.println("age should be grater than 9");
       }


       if (amazonUser.getPassword() == amazonUser.getCnfPwd()) {
               isPwdValid=true;
           }
       else {
               System.out.println("password is not matching");
           }

           if (isLoginIdValid && isPhoneNumberValid && isPasswordIsValid && isCnfPwdIsValid && isAgeValid && isPwdValid) {
                   System.out.println("user is valid");
                   isUserValid = true;
               } else {
                   System.out.println("user is not valid");
               }
       return isUserValid;


       }

       public  void getProductDetails(Product product){
       System.out.println("product is is "+product.getProductId());
           System.out.println("product name is "+product.getProductName());
           System.out.println("product price is "+product.getProductPrice());
           System.out.println("product brand is "+product.getProductBrand());
           System.out.println("product description is "+product.getProductDescription());
           System.out.println("dicount on product is "+product.getDiscountOnProduct());
       }

    public void getDetails(AmazonUser amazonUser){

        System.out.println("login id is:"+amazonUser.getLoginId());
        System.out.println("password is:"+amazonUser.getPassword());
        System.out.println("confirm password:"+amazonUser.getCnfPwd());
        System.out.println("phone number is "+amazonUser.getPhoneNumber());
    }
   }


