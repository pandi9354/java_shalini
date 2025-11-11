// Understanding the Student Class
// java
// class Student {
//     String name;       // Field (or attribute)
//     int age;           // Field (or attribute)
//     void study() {     // Method
//         System.out.println(name + " is studying.");
//     }
// }
// ✅ Key Components Explained
// Student: This is a class — a blueprint for creating objects (students).

// name and age: These are fields (also called instance variables or attributes) that hold data about each student.

// study(): This is a method — a function that defines behavior for the student.

// 🧠 Think of it like this:
// The class defines what a student is and can do.

// The fields store information about the student.

// The methods define what actions the student can perform.

// To create an object using a class in Java, you use the new keyword followed by the class constructor. Here's how you can do it with your Student class:

// 🧪 Example: Creating and Using a Student Object
// java
// public class Main {
//     public static void main(String[] args) {
//         // Create an object of Student
//         Student s1 = new Student();

//         // Assign values to the object's fields
//         s1.name = "Alice";
//         s1.age = 20;

//         // Call the method
//         s1.study();  // Output: Alice is studying.
//     }
// }
// 🔍 Breakdown:
// Student s1 = new Student(); → Creates a new Student object named s1.

// s1.name = "Alice"; → Sets the name field of s1.

// s1.age = 20; → Sets the age field of s1.

// s1.study(); → Calls the study() method, which prints a message.

public class Student {
    String name;
    int age;
    String grade;
    int[] marks = new int[3]; // 3 subjects

    public Student(String name, int age, String grade, int[] marks) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.marks = marks;
    }

    public double calculateAverage() {
        int total = 0;
        for (int m : marks) total += m;
        return total / 3.0;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Average Marks: " + calculateAverage());
    }
}
  

// 🔹 Recap Key Points

// Class = blueprint

// Object = instance

// Attributes = data

// Methods = behavior

// new keyword = used to create object

// Constructor = initializes object

// Primitive vs Composite types

// Abstraction hides details

// Class can create multiple objects (factory concept)