package bai1.business;

import bai1.entity.Product;

import java.util.*;

public class ProductBusiness {
    private final List<Product> productList = new ArrayList<>();

    public void addProduct(Scanner scanner){
       Product product = new Product();
       product.inputData(scanner);
       productList.add(product);
        System.out.println("Them moi xong");
    }

    public void displayProducts(){
        for(Product product:productList){
            System.out.println(product.toString());
        }
    }
    public  Product findById(int id){
        for(Product product:productList){
            if (product.getProductId() == id){
                return product;
            }
        }
        return null;
    }
    public void editProduct(Scanner scanner){
        System.out.println("Nhap vao ma san pham can sua : ");
        int id = Integer.parseInt(scanner.nextLine());
        Product product = findById(id);
        if(product != null){
            System.out.println("Nhap vao thong tin moi :");
            product.inputData(scanner);
        } else {
            System.err.println("Khong tim thay san pham");
        }
    }
    public void deleteProduct(Scanner scanner){
        System.out.println("Nhap vao ma san pham can xoa : ");
        int id = Integer.parseInt(scanner.nextLine());
        if(findById(id) != null){
            productList.remove(findById(id));
        } else {
            System.err.println("Khong tim thay san pham");
        }
    }

    public void search(Scanner scanner){
        System.out.println("Nhap vao ten can tim : ");
        String keyword = scanner.nextLine();
        for (Product product:productList){
            if (product.getProductName().toLowerCase().contains(keyword.toLowerCase())){
                System.out.println(product.toString());
            }
        }
    }

    public void sortByPriceAsc(){
        productList.sort(((o1, o2) -> (int) (o1.getProductPrice() - o2.getProductPrice())));
        displayProducts();
    }

    public void statistics(){
        // tong san pham
        System.out.println("Tong san pham :"+productList.size());
        // san pham theo danh muc
        Map<String,Integer> map = new HashMap<>();
        for (Product product:productList){
            map.put(product.getCategory(),map.getOrDefault(product.getCategory(),0)+1);
        }

        for (Map.Entry<String,Integer> entry:map.entrySet()){
            System.out.println(entry.getKey()+" : co "+entry.getValue() + "san pham");
        }
    }
}
