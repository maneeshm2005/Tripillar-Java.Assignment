package Module1.com;
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        char grade;

        if (marks >= 90)
            grade = 'A';
        else if (marks >= 70)
            grade = 'B';
        else if (marks >= 50)
            grade = 'C';
        else if (marks >= 35)
            grade = 'D';
        else
            grade = 'F';

        switch (grade) {
            case 'A':
                System.out.println("S");
                break;
            case 'B':
                System.out.println("B");
                break;
            case 'C':
                System.out.println("C");
                break;
            case 'D':
                System.out.println("D");
                break;
            default:
                System.out.println("F");
        }
    }
}