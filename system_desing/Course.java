package system_desing;

public class Course {
    private String courseName;
    private int capacity;
    private Student[] students;
    private int enrolled;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
        this.students = new Student[capacity];
        this.enrolled = 0;
    }

    public boolean enrollStudent(Student student) {
        for (int i = 0; i < enrolled; i++) {
            if (students[i].getId() == student.getId()) {
                System.out.println("ID: " + student.getId() + " is already enrolled in " + courseName);
                return false;
            }
        }
        if (enrolled < capacity) {
            students[enrolled] = student;
            enrolled++;
            return true;
        } else {
            System.out.println("Course " + courseName + " is full");
            return false;
        }
    }

    public void showStudent() {
        System.out.println("Students in " + courseName + ":");
        for (int i = 0; i < enrolled; i++) {
            System.out.println(" " + students[i].getName() + ", id: " + students[i].getId());
        }
    }
}
