package colection.comparable;

public class Emp implements Comparable<Emp> {
    private double salary;

    public Emp(double salary) {
        this.salary = salary;
    }

    @Override
    public int compareTo(Emp o) {
        return (int) (o.salary - this.salary);
    }

    public double getSalary() {
        return salary;
    }
}
