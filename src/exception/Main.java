package exception;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        System.out.println("Nhap vao ten san pham ");
        String productName = scanner.nextLine();
        System.out.println("Nhap vao so chia");
        int n = scanner.nextInt();
        System.out.println("Nhap vao so bi chia");
        int m = scanner.nextInt();
        try {
            System.out.println(n / m);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } finally{
            System.out.println("Da xong");
        }

    }
}
