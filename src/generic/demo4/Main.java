package generic.demo4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Math<Integer> integerMath = new Math<>(1);
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(1);
        list.add(1);
        Set<Integer>  set = new HashSet<>();
        set.add(1);
        set.add(1);
    }
}
