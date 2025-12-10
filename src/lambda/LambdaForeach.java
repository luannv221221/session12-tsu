package lambda;

import java.util.ArrayList;
import java.util.List;

public class LambdaForeach {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("hello");
        list.add("world");
        list.add("Khanh");

        for(String s: list) {
            System.out.println(s);
        }
        list.forEach(System.out::println);
    }
}
