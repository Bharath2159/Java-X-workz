package com.xworkz.Amazon.Amazon2;

import com.xworkz.Amazon.AmazonProduct.Product;

public class ProductValidator {
    Product product;
public boolean addProduct(Product product){



    boolean isProductAdded=false;
    AmazonBackend amazonBackend=new AmazonBackend();
    boolean result=amazonBackend.validateProductDetails(product);

    if(result){
        this.product=product;
        isProductAdded=true;
    }else {
        System.out.println("product is not valid");
    }



    return  isProductAdded;
}


}
