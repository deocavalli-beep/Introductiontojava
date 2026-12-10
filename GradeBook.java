import java.util.Scanner;

public class GradeBook {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] students = new String[3];
        String[] subjects = {"Math", "English", "Science"};

        // 2D array to store students' scores
        int[][] scores = new int[3][3];

        // Collect students' names and scores
        for (int i = 0; i < students.length; i++) {

            System.out.print("Enter student name: ");
            students[i] = input.nextLine();

            for (int j = 0; j < subjects.length; j++) {

                System.out.print("Enter " + subjects[j] + " score: ");
                scores[i][j] = input.nextInt();
            }

            input.nextLine();
            System.out.println();
        }

        // Display gradebook
        System.out.println("===== SCHOOL GRADEBOOK =====");

        for (int i = 0; i < students.length; i++) {

            int total = 0;

            System.out.println("Student: " + students[i]);

            for (int j = 0; j < subjects.length; j++) {

                System.out.println(subjects[j] + ": " + scores[i][j]);

                total = total + scores[i][j];
            }

            double average = (double) total / subjects.length;

            char grade;

            if (average >= 70) {
                grade = 'A';
            } else if (average >= 60) {
                grade = 'B';
            } else if (average >= 50) {
                grade = 'C';
            } else if (average >= 45) {
                grade = 'D';
            } else if (average >= 40) {
                grade = 'E';
            } else {
                grade = 'F';
            }

            System.out.println("Total Score: " + total);
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Grade: " + grade);
            System.out.println("--------------------------");
        }

        input.close();
    }
}
