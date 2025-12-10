package bai1.entity;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Product {
    private int productId;
    private String productName;
    private float productPrice;
    private String category;
    private int quantity;
    private static int count = 1;
    private static Set<String> productNames = new HashSet<>();
    public Product() {
        this.productId = count++;
    }

    public Product(int productId, String productName, float productPrice, String category, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.category = category;
        this.quantity = quantity;
    }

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

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void inputData(Scanner scanner) {
        // nhap ten san pham
        while (true) {
            System.out.println("Nhap vao ten san pham ");
            String productName = scanner.nextLine();
            if(productName.length() <= 10 || productName.length() >= 50) {
                System.err.println("Ten san pham tu 10 - 50 ky tu");
            } else if(productNames.contains(productName)) {
                System.err.println("Ten san pham da ton tai");
            } else {
                this.productName = productName;
                productNames.add(productName);
                break;
            }
        }
        // gia san pham
        while (true) {
            try {
                System.out.println("Nhap vao gia san pham");
                float productPrice = Float.parseFloat(scanner.nextLine());
                if (productPrice <= 0) {
                    System.err.println("Gia san pham phai lon hon 0");
                }else {
                    this.productPrice = productPrice;
                    break;
                }
            } catch (Exception e){
                System.err.println("Vui long nhap so");
            }

        }

        // nhap ma danh muc
        System.out.println("Nhap vao ma danh muc : ");
        this.category = scanner.nextLine();
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productPrice=" + productPrice +
                ", category='" + category + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
