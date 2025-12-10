package colection.comparator;

import java.util.Comparator;

public class Emp{
    private int salary;
    private int age;

    public Emp() {
    }

    public Emp(int salary, int age) {
        this.salary = salary;
        this.age = age;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


}
