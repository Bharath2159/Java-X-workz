package com.xworkz.Amazon.AmazonProduct;

public class Product {

    private int productId;
    private String productName;
    private String productPrice;
    private String productBrand;
    private String productDescription;
    private String discountOnProduct;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(String productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductBrand() {
        return productBrand;
    }

    public void setProductBrand(String productBrand) {
        this.productBrand = productBrand;
    }

    public String getDiscountOnProduct() {
        return discountOnProduct;
    }

    public void setDiscountOnProduct(String discountOnProduct) {
        this.discountOnProduct = discountOnProduct;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }
}
