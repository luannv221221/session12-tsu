package bai1;

import bai1.business.ProductBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductBusiness productBusiness = new ProductBusiness();
        do {
            System.out.println("*********************QUẢN LÝ SẢN PHẨM********************");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm theo mã sản phẩm");
            System.out.println("4. Xóa sản phẩm theo mã sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Thong ke");
            System.out.println("8. Thoat");
            System.out.println("Lua chon tu 1 - 7");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    productBusiness.addProduct(sc);
                    break;
                case 2:
                    productBusiness.displayProducts();
                    break;
                case 3:
                    productBusiness.editProduct(sc);
                    break;
                case 4:
                    productBusiness.deleteProduct(sc);
                    break;
                case 5:
                    productBusiness.search(sc);
                    break;
                case 6:
                    productBusiness.sortByPriceAsc();
                    break;
                case 7:
                    productBusiness.statistics();
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.err.println("Invalid choice.");
            }
        } while (true);
    }
}
