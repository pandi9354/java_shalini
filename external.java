// 🏫 Structure of a Java Class

// A class in Java has two main parts:

// External Wrapper – defines the outer structure of the class (visibility and general information).

// Internal Contents – contains the actual data and behavior inside the class.

// ⚙️ 1️⃣ External Wrapper

// The external wrapper defines how the class can be accessed and includes:

// Access Specifier (who can use it)

// Instance Variables (object-level variables)

// Class Variables (shared across all objects)

// ⚙️ 2️⃣ Internal Contents

// These are the parts inside the class that define how it works:

// Local Variables

// Constructors

// Member Methods

// 🧩 Let’s see a Java Example to Understand All These
// // ---------- External Wrapper ----------
// public class Student {

//     // Access specifier: 'public' means this class can be accessed anywhere

//     // ---------- Instance Variable ----------
//     // Each object has its own copy
//     String name;
//     int age;

//     // ---------- Class Variable ----------
//     // Shared by all objects (also called static variable)
//     static String schoolName = "Sunrise Public School";

//     // ---------- Constructor ----------
//     // Used to initialize instance variables
//     public Student(String name, int age) {
//         this.name = name;
//         this.age = age;
//     }

//     // ---------- Member Method ----------
//     // Defines behavior of the object
//     public void displayDetails() {
//         // ---------- Local Variable ----------
//         // Declared inside a method, used temporarily
//         char grade = 'A';

//         System.out.println("Name: " + name);
//         System.out.println("Age: " + age);
//         System.out.println("School: " + schoolName);
//         System.out.println("Grade: " + grade);
//     }
// }

// 🔹 Another Class to Run the Code
// public class Main {
//     public static void main(String[] args) {
//         Student s1 = new Student("Priya", 14);
//         Student s2 = new Student("Rahul", 15);

//         s1.displayDetails();
//         System.out.println("---------------------");
//         s2.displayDetails();
//     }
// }

// | **Part**               | **Definition**                                             | **In Code Example**                    |
// | ---------------------- | ---------------------------------------------------------- | -------------------------------------- |
// | **Access Specifier**   | Defines visibility (public, private, protected, default).  | `public class Student`                 |
// | **Instance Variables** | Belong to each object.                                     | `String name; int age;`                |
// | **Class Variables**    | Shared by all objects (declared with `static`).            | `static String schoolName`             |
// | **Local Variables**    | Declared inside a method or constructor, used temporarily. | `char grade = 'A';`                    |
// | **Constructors**       | Special method to initialize objects.                      | `public Student(String name, int age)` |
// | **Member Methods**     | Define actions/behaviors of the class.                     | `displayDetails()`                     |


// 🔍 How They Work Together

// Class = Blueprint

// Constructor = Initializes new object

// Instance Variables = Unique data for each object

// Class Variable = Common data for all

// Local Variable = Used inside methods

// Methods = Perform tasks using these variables
