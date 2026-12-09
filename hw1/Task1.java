package hw1;

// SALAH ZAKY - 2026-12-09
public class Task1 {
    public static void main(String[] args) {
        /* Student Card program
           This program prints an ID card about the student. */

        String name = "Salah Zaky";       // student's full name
        int age = 19;                    // student's age
        double gpa = 3.75;               // student's GPA
        char firstLetter = 'S';          // first letter of the student's name
        boolean likesJava = true;        // does the student like Java?

        System.out.println("===== Student Card =====");
        System.out.print("Name: ");
        System.out.println(name);
        System.out.print("Age: ");
        System.out.println(age);
        System.out.print("GPA: ");
        System.out.println(gpa);
        System.out.print("First letter: ");
        System.out.println(firstLetter);
        System.out.print("Likes Java? ");
        System.out.println(likesJava);
        System.out.println("========================");
    }
}
