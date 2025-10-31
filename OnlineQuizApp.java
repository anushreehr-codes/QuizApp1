import java.util.*;

class Question {
    String questionText;
    List<String> options;
    int correctOption;

    Question(String questionText, List<String> options, int correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }
}

public class OnlineQuizApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> quiz = new ArrayList<>();

        // Adding quiz questions
        quiz.add(new Question("1. What is the size of int in Java?",
                Arrays.asList("A. 2 bytes", "B. 4 bytes", "C. 8 bytes", "D. 1 byte"), 2));

        quiz.add(new Question("2. Which keyword is used to inherit a class in Java?",
                Arrays.asList("A. implement", "B. extends", "C. inherits", "D. super"), 2));

        quiz.add(new Question("3. Which collection allows duplicate elements?",
                Arrays.asList("A. Set", "B. Map", "C. List", "D. None of these"), 3));

        quiz.add(new Question("4. Which loop is guaranteed to execute at least once?",
                Arrays.asList("A. for", "B. while", "C. do-while", "D. enhanced for"), 3));

        quiz.add(new Question("5. Which method is used to get input from user in Java?",
                Arrays.asList("A. input()", "B. get()", "C. next()", "D. read()"), 3));

        int score = 0;

        System.out.println("Welcome to the Online Quiz App!");
        System.out.println("Answer each question by entering the option number (1-4).");
        System.out.println("-----------------------------------------------------------");

        // Loop through questions
        for (Question q : quiz) {
            System.out.println(q.questionText);
            for (String option : q.options) {
                System.out.println(option);
            }

            System.out.print("Your answer: ");
            int answer = sc.nextInt();

            if (answer == q.correctOption) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: Option " + q.correctOption + "\n");
            }
        }

        // Final score
        System.out.println("-----------------------------------------------------------");
        System.out.println("Quiz Completed!");
        System.out.println("Your Final Score: " + score + "/" + quiz.size());
        System.out.println("-----------------------------------------------------------");

        sc.close();
    }
}
