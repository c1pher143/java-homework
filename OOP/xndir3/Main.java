package xndir3;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("A");
        Employee e2 = new Employee("B", 30000);
        Employee e3 = new Employee("C", 55000.25);

        e1.printInfo(); //ktpi 0.0 defaultov
        e2.printInfo();
        e3.printInfo();
    }
}
