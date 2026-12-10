package xndir2;

public class Main {
    public static void main(String[] args) {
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

        java.showStudent();
        math.showStudent();
    }
}