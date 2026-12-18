package udemy.javaspringboot;

/**
 * Build a Student Profile
 * Build a Student class that represents a student enrolled in a course.
 *
 * The class should contain these instance variables:
 * String name
 * int age
 * String course
 * double marks
 *
 * Create a constructor:
 * Student(String name, int age, String course, double marks)
 * Use the constructor parameters to initialize the object's instance variables.
 * Implement these methods:
 * boolean hasPassed()
 * Return true when the student's marks are 40 or higher.
 * Otherwise, return false.
 * String getProfile()
 * Return the student's name and course in this exact format:
 * Ananya is studying Spring Boot
 * void updateMarks(double marks)
 * Update the marks stored for that student.
 * Each Student object should maintain its own state. Updating one student's marks should not affect another student.
 *
 * Learning Objective: Create and work with Java objects using instance variables, constructors, the "this" keyword, and instance methods.
 */

class Student {
    String name;
    int age;
    String course;
    double marks;

    Student(String name, int age, String course, double marks) {
        // TODO: initialize all instance variables
        // Use the this keyword where needed
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    boolean hasPassed() {
        if (this.marks >= 40)
            return true;
        return false; // TODO
    }

    String getProfile() {
        return this.name + " is studying " + this.course; // TODO
    }

    void updateMarks(double marks) {
        // TODO: update this student's marks
        this.marks = marks;
    }
}

public class Ex5_BuildStudentProfile {
    public static void main(String[] args) {
        Student student = new Student("Shashank", 25, "AWS Services", 55);
        Student kiran = new Student("Kiran", 22, "Spring Boot", 89);
        Student rahul = new Student("Rahul", 21, "Java", 19);

        System.out.println("Student profile: " + student.getProfile());
        System.out.println("Has passed? " + student.hasPassed());
        System.out.println("-----------------------------------------------------------------");
        System.out.println("Student profile: " + kiran.getProfile());
        System.out.println("Has passed? " + kiran.hasPassed());
        System.out.println("-----------------------------------------------------------------");
        System.out.println("Student profile: " + rahul.getProfile());
        System.out.println("Has passed? " + rahul.hasPassed());

    }
}
