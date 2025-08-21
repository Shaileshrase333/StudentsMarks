package ExceptionHandling16July.StudentsMarks;

import java.util.Scanner;

public class StudentsMarks {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter marks for Subject 1: ");
            int m1 = sc.nextInt();

            System.out.print("Enter marks for Subject 2: ");
            int m2 = sc.nextInt();

            System.out.print("Enter marks for Subject 3: ");
            int m3 = sc.nextInt();


            if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100) {
                throw new InvalidMarksException("Marks must  between 0 and 100.");
            }


            int avg = (m1 + m2 + m3) / 3;


            if (avg < 35) {
                throw new FailException("You have failed. Average: " + avg);
            }


            System.out.println("passed! Average: " + avg);
            if (avg >= 75) {
                System.out.println("Grade: A");
            } else if (avg >= 60) {
                System.out.println("Grade: B");
            } else {
                System.out.println("Grade: C");
            }

        } catch (InvalidMarksException | FailException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Result processing complete.");
        }

        sc.close();
    }
}
