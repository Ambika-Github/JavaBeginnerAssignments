package t08_objects;

// Task: Create a Student class, make an object and display its details.
public class StudentDemo {
    public static void main(String[] args) {
        Student s = new Student("Ravi", 101);
        s.display();
    }
}

class Student {
    String name;
    int rollNumber;

    Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll number: " + rollNumber);
    }
}
