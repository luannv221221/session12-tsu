package lambda;

public class Demo1 {
    public static void main(String[] args) {
        IDemo iDemo = new IDemo() {
            public void hello(String name) {
                System.out.println("hello" + name);
            }
        };
        iDemo.hello("Khanh");
        IDemo iDemo2 = name-> System.out.println("hello"+name);
        iDemo2.hello("Khanh");
    }
}
