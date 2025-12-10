package generic.demo3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void printList(List<?> list){
       for(Object obj:list){
           System.out.println(obj);
       }
    }
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        Main.printList(list);
        List<String> list2 = new ArrayList<>();
        list2.add("A");
        list2.add("B");
        Main.printList(list2);
    }
}
