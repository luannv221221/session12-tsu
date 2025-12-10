package colection.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Emp> list = new ArrayList<>();
        list.add(new Emp(100));
        list.add(new Emp(300));
        list.add(new Emp(200));

        Collections.sort(list);
        for (Emp emp : list) {
            System.out.println(emp.getSalary());
        }
    }
}
