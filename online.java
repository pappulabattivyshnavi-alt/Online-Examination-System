
import java.util.Scanner;

public class OnlineExaminationSystem {

    static Scanner sc = new Scanner(System.in);

    static String[] questions = {
        "1. Which language is used for Android development?",
        "2. Which company developed Java?",
        "3. What is the size of int in Java?",
        "4. Which keyword creates an object?",
        "5. Which method is the entry point in Java?"
    };

    static String[][] options = {
        {"A. Java", "B. HTML", "C. CSS", "D. SQL"},
        {"A. Microsoft", "B. Sun Microsystems",
         "C. Google", "D. IBM"},
        {"A. 2 bytes", "B. 4 bytes",
         "C. 8 bytes", "D. 1 byte"},
        {"A. class", "B. new",
         "C. static", "D. void"},
        {"A. start()", "B. run()",
         "C. main()", "D. print()"}
    };

    static char[] answers = {'A', 'B', 'B', 'B', 'C'};

    public static void main(String[] args) {

        int score = 0;

        System.out.println("===== ONLINE EXAMINATION SYSTEM =====");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome " + name);
        System.out.println("Answer the following questions:");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter Your Answer (A/B/C/D): ");
            String input = sc.nextLine().trim().toUpperCase();

            if (input.length() == 1 &&
                input.charAt(0) == answers[i]) {

                score++;
            }
        }

        System.out.println("\n===== EXAM RESULT =====");
        System.out.println("Student Name: " + name);
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " +
                (questions.length - score));

        System.out.println("Total Marks: " + score + "/"
                + questions.length);

        double percentage =
                (score * 100.0) / questions.length;

        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 40) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        System.out.println("\nThank You for Attending the Exam!");

        sc.close();
    }
}
