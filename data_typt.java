// | **User-defined data type**                                             | **Primitive data type**                                                          |
// | ---------------------------------------------------------------------- | -------------------------------------------------------------------------------- |
// | 1. These data types are created by the users.                          | 1. These are built-in data types provided by Java.                               |
// | 2. A user-defined data type includes a number of primitive data types. | 2. A primitive data type is an independent component (it stores only one value). |
// 🧠 In Simple Words
// 🔹 Primitive Data Types

// Already built into Java.

// Store a single value.

// Examples: int, float, char, boolean, double.

// 🧩 Example:

// int age = 15;          // integer type
// char grade = 'A';      // character type
// boolean isPassed = true;  // boolean type


// Each variable here stores one piece of data only — they are independent.

// 🔹 User-Defined Data Types

// Created by programmers (users).

// Combine multiple primitive data types.

// Examples: Class, Array, Interface, Enum.

// 🧩 Example (Class Example):

// // User-defined data type: Student class
// public class Student {
//     // Primitive data types inside
//     String name;   // composite type (uses char internally)
//     int age;       // primitive
//     char grade;    // primitive
//     boolean isPassed; // primitive

//     // Constructor
//     public Student(String name, int age, char grade, boolean isPassed) {
//         this.name = name;
//         this.age = age;
//         this.grade = grade;
//         this.isPassed = isPassed;
//     }

//     // Method to display details
//     public void displayDetails() {
//         System.out.println("Name: " + name);
//         System.out.println("Age: " + age);
//         System.out.println("Grade: " + grade);
//         System.out.println("Passed: " + isPassed);
//     }
// }


// 🧩 Main Class to Use It:

// public class Main {
//     public static void main(String[] args) {
//         // Creating object of user-defined data type
//         Student s1 = new Student("Priya", 14, 'A', true);

//         // Display details
//         s1.displayDetails();
//     }
// }

// 🧾 Output
// Name: Priya
// Age: 14
// Grade: A
// Passed: true

// ⚙️ Summary
// | **Aspect**      | **Primitive Data Type**   | **User-Defined Data Type**     |
// | --------------- | ------------------------- | ------------------------------ |
// | **Created by**  | Java language             | User/programmer                |
// | **Example**     | int, char, float, boolean | Class, Array, Enum             |
// | **Data stored** | Single value              | Combination of many values     |
// | **Dependency**  | Independent               | Depends on primitives          |
// | **Memory**      | Fixed                     | May contain multiple variables |
