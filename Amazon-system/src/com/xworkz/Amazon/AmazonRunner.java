package com.xworkz.Amazon;

import com.xworkz.Amazon.Amazon1.AmazonUser;
import com.xworkz.Amazon.Amazon2.AmazonBackend;
import com.xworkz.Amazon.Amazon2.ProductValidator;
import com.xworkz.Amazon.AmazonProduct.Product;

public class AmazonRunner {
    public static void main(String[] args) {
        AmazonUser amazonUser=new AmazonUser();
        Product product=new Product();
        product.setDiscountOnProduct("50%");
        product.setProductBrand("roadstar");
        product.setProductDescription("shirt");
        product.setProductId(123);
        product.setProductName("shirt");
        product.setProductPrice("999.0");



        amazonUser.setLoginId("kruthik@gmail.com");
        amazonUser.setPassword("kruthik@224");
        amazonUser.setCnfPwd("uthik@224");
        amazonUser.setPhoneNumber(78767787);
        amazonUser.setAge(23);

        AmazonBackend amazonBackend=new AmazonBackend();
//        boolean result=amazonBackend.getUserDetails(amazonUser);

        ProductValidator productValidator=new ProductValidator();

        boolean result1= productValidator.addProduct(product);



            amazonBackend.getDetails(amazonUser);

            if(result1){
                amazonBackend.getProductDetails(product);
            }else {
                System.out.println("product is not valid");
            }




    }
}
