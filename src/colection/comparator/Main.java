package colection.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Emp> list = new ArrayList<>();
        list.add(new Emp(100,18));
        list.add(new Emp(50,17));
        list.add(new Emp(150,19));
//        list.sort((o1, o2) -> o1.getSalary() - o2.getSalary());
        list.sort((o1, o2) -> o1.getAge() - o2.getAge());
        for(Emp e : list){
            System.out.println(e.getAge()+"Luong"+e.getSalary());
        }
    }
}
