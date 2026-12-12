package system_desing;

public class Main {
    public static void main(String[] args) {
        System.out.println("1. Book and Library");
        Book a = new Book("aaaa", "A A", 10.25);
        Book b = new Book("bbbb", "B B", 12.50);
        Book c = new Book("cccc", "C C", 14.15);
        Book d = new Book("dddd", "D D", 50.25);
        Book e = new Book("eeee", "E E", 5.75);

        Library lib1 = new Library("Arajin system_desing.Library", 5);
        Library lib2 = new Library("Erkrord system_desing.Library", 5);

        lib1.addBook(a);
        lib1.addBook(b);
        lib1.addBook(c);

        lib2.addBook(c);
        lib2.addBook(d);
        lib2.addBook(e);

        lib1.showBooks();
        System.out.println();
        lib2.showBooks();
        System.out.println();

        System.out.println("2. Student and Course");
        Student s1 = new Student("A", 1);
        Student s2 = new Student("B", 2);
        Student s3 = new Student("C", 3);
        Student s4 = new Student("D", 4);
        Student s5 = new Student("E", 2);
        Student s6 = new Student("F", 1);

        Course java = new Course("Java", 4);
        Course math = new Course("Math", 4);

        s1.enroll(java);
        s2.enroll(java);
        s3.enroll(java);
        s6.enroll(java); //petq a chtoxi

        s4.enroll(math);
        s5.enroll(math);
        s1.enroll(math);
        s2.enroll(math);

        System.out.println();
        java.showStudent();
        System.out.println();
        math.showStudent();
        System.out.println();

        System.out.println("3. Employee");
        Employee e1 = new Employee("A");
        Employee e2 = new Employee("B", 30000);
        Employee e3 = new Employee("C", 55000.25);

        e1.printInfo(); //ktpi 0.0 defaultov
        e2.printInfo();
        e3.printInfo();
    }
}
