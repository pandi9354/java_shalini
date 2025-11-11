// 🔑 Access Specifiers in Java
// 📘 Definition

// Access specifiers are keywords used to control the visibility (accessibility) of classes, variables, methods, and constructors in Java.

// They define where (from which part of the program) a particular class member (like a variable or method) can be accessed.

// In simple words:

// They decide who can see or use what part of your class.
 
// | **Specifier**            | **Where it can be accessed**                                                                      | **Example Usage**              |
// | ------------------------ | ------------------------------------------------------------------------------------------------- | ------------------------------ |
// | **Public**               | Accessible *from anywhere* (same class, same package, or different package).                      | `public int age;`              |
// | **Private**              | Accessible *only within the same class*.                                                          | `private int rollNo;`          |
// | **Protected**            | Accessible *within the same class, same package, and by subclasses (even in different packages).* | `protected String schoolName;` |
// | **Default (no keyword)** | Accessible *only within the same package.*                                                        | `int marks;`                   |


// 🧩 Java Example: Showing All Access Specifiers
// // File: Student.java
// public class Student {
//     // 1. Public - accessible anywhere
//     public String name = "Priya";

//     // 2. Private - accessible only inside this class
//     private int rollNo = 101;

//     // 3. Protected - accessible inside subclass or same package
//     protected String school = "Sunrise Public School";

//     // 4. Default (no specifier) - accessible only in same package
//     int age = 14;

//     // Method to show private data
//     public void display() {
//         System.out.println("Roll No (Private): " + rollNo);
//     }
// }

// 🧩 Accessing the Members in Another Class
// // File: Main.java
// public class Main {
//     public static void main(String[] args) {
//         Student s = new Student();

//         System.out.println("Name (Public): " + s.name);       // ✅ Allowed
//         // System.out.println(s.rollNo);                      // ❌ Error: private
//         System.out.println("School (Protected): " + s.school); // ✅ Allowed (same package)
//         System.out.println("Age (Default): " + s.age);         // ✅ Allowed (same package)
        
//         s.display(); // ✅ Can access private through public method
//     }
// }

// 🧠 Output
// Name (Public): Priya
// School (Protected): Sunrise Public School
// Age (Default): 14
// Roll No (Private): 101  

// | **Access Specifier**     | **Same Class** | **Same Package** | **Subclass (Other Package)** | **Other Packages** |
// | ------------------------ | -------------- | ---------------- | ---------------------------- | ------------------ |
// | **Public**               | ✅              | ✅                | ✅                            | ✅                  |
// | **Private**              | ✅              | ❌                | ❌                            | ❌                  |
// | **Protected**            | ✅              | ✅                | ✅                            | ❌                  |
// | **Default (No Keyword)** | ✅              | ✅                | ❌                            | ❌                  |


// 🔍 In short:

// Public → Open to all.

// Private → Hidden from everyone except the same class.

// Protected → Shared with subclasses.

// Default → Shared only within the same package.