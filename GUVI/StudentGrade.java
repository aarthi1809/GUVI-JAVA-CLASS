/*  write a Java program that accepts:
Student Name
Marks in 5 subjects
Calculate:
Total Marks
Average
Grade using the following rules:
Avg ≥ 85 → Grade A
Avg ≥ 70 → Grade B
Avg ≥ 50 → Grade C
Else → Fail
*/
import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        int[] marks = new int[5];
        int total = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        double average = total / 5.0;

        String grade;
        if (average >= 85) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 50) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        System.out.println("\n----- Result -----");
        System.out.println("Name         : " + name);
        System.out.println("Total Marks  : " + total);
        System.out.printf("Average      : %.2f%n", average);
        System.out.println("Grade        : " + grade);

        sc.close();
    }
}