

import java.util.Scanner;

public class GradeReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Student Grade Report ===");

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int subjectCount = sc.nextInt();
        sc.nextLine(); 
        String[] subjects = new String[subjectCount];
        int[] marks = new int[subjectCount];
        int total = 0;

        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Enter subject name " + (i + 1) + ": ");
            subjects[i] = sc.nextLine();

            System.out.print("Enter marks for " + subjects[i] + ": ");
            marks[i] = sc.nextInt();
            sc.nextLine(); 

            total += marks[i];
        }

        double average = total / (double) subjectCount;
        String grade;

        if (average >= 90) grade = "A (Excellent)";
        else if (average >= 75) grade = "B (Good)";
        else if (average >= 60) grade = "C (Average)";
        else grade = "D (Needs Improvement)";

        System.out.println("\n--- Report Card ---");
        System.out.println("Student: " + name);
        for (int i = 0; i < subjectCount; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }
        System.out.println("Total Marks: " + total);
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}