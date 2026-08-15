import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

// =========================
// Question Class
// =========================
class Question {
    private String question;
    private String[] options;
    private int correctAnswer;
    private String difficulty;

    public Question(String question, String[] options,
                    int correctAnswer, String difficulty) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.difficulty = difficulty;
    }

    public String getQuestion() {
        return question;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void displayQuestion() {
        System.out.println("\n" + question);

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }
}

// =========================
// Java Question Class
// Inheritance
// =========================
class JavaQuestion extends Question {

    public JavaQuestion(String question, String[] options,
                        int correctAnswer, String difficulty) {
        super(question, options, correctAnswer, difficulty);
    }
}

// =========================
// Player Class
// =========================
class Player {
    private String name;
    private int score;
    private int totalQuestions;

    public Player(String name) {
        this.name = name;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void increaseScore() {
        score++;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public double getPercentage() {
        return ((double) score / totalQuestions) * 100;
    }
}

// =========================
// Quiz Class
// =========================
class Quiz {

    private ArrayList<Question> questions;
    private Random random;

    public Quiz() {
        questions = new ArrayList<>();
        random = new Random();
        loadQuestions();
    }

    // =========================
    // Add Questions
    // =========================
    private void loadQuestions() {

        questions.add(new JavaQuestion(
                "Which keyword is used to create a class in Java?",
                new String[]{"class", "Class", "new", "object"},
                1,
                "Easy"
        ));

        questions.add(new JavaQuestion(
                "Which method is the starting point of a Java program?",
                new String[]{"start()", "run()", "main()", "begin()"},
                3,
                "Easy"
        ));

        questions.add(new JavaQuestion(
                "Which keyword is used for inheritance?",
                new String[]{"inherits", "extends", "inherit", "super"},
                2,
                "Easy"
        ));

        questions.add(new JavaQuestion(
                "Which concept hides internal implementation details?",
                new String[]{"Inheritance", "Polymorphism",
                        "Abstraction", "Compilation"},
                3,
                "Medium"
        ));

        questions.add(new JavaQuestion(
                "Which collection stores elements dynamically?",
                new String[]{"Array", "ArrayList", "String", "int"},
                2,
                "Medium"
        ));

        questions.add(new JavaQuestion(
                "Which keyword is used to create an object?",
                new String[]{"create", "object", "new", "make"},
                3,
                "Easy"
        ));

        questions.add(new JavaQuestion(
                "Which OOP concept allows the same method to behave differently?",
                new String[]{"Encapsulation", "Polymorphism",
                        "Inheritance", "Abstraction"},
                2,
                "Medium"
        ));

        questions.add(new JavaQuestion(
                "Which keyword prevents a class from being inherited?",
                new String[]{"static", "private", "final", "protected"},
                3,
                "Hard"
        ));

        questions.add(new JavaQuestion(
                "Which block is used to handle exceptions?",
                new String[]{"if-else", "try-catch",
                        "switch", "for"},
                2,
                "Medium"
        ));

        questions.add(new JavaQuestion(
                "Which access modifier provides the highest restriction?",
                new String[]{"public", "protected",
                        "private", "default"},
                3,
                "Hard"
        ));
    }

    // =========================
    // Start Quiz
    // =========================
    public void startQuiz(Player player, int numberOfQuestions) {

        player.setTotalQuestions(numberOfQuestions);

        ArrayList<Question> selectedQuestions =
                new ArrayList<>(questions);

        System.out.println("\n================================");
        System.out.println("          QUIZ STARTED");
        System.out.println("================================");

        for (int i = 0; i < numberOfQuestions; i++) {

            int index = random.nextInt(selectedQuestions.size());

            Question question =
                    selectedQuestions.remove(index);

            question.displayQuestion();

            int answer = getAnswer();

            if (answer == question.getCorrectAnswer()) {

                System.out.println("Correct Answer! ✓");
                player.increaseScore();

            } else {

                System.out.println("Wrong Answer!");

                System.out.println(
                        "Correct Answer: " +
                        question.getOptions()
                                [question.getCorrectAnswer() - 1]
                );
            }
        }

        showResult(player);
    }

    // =========================
    // Get User Answer
    // =========================
    private int getAnswer() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            try {

                System.out.print("Your Answer (1-4): ");

                int answer =
                        Integer.parseInt(scanner.nextLine());

                if (answer >= 1 && answer <= 4) {
                    return answer;
                }

                System.out.println(
                        "Please enter a number between 1 and 4."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input! Enter a number."
                );
            }
        }
    }

    // =========================
    // Show Result
    // =========================
    private void showResult(Player player) {

        System.out.println("\n================================");
        System.out.println("           QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Player      : " + player.getName());
        System.out.println("Score       : " + player.getScore()
                + "/" + 5);
        System.out.printf("Percentage  : %.2f%%\n",
                player.getPercentage());

        if (player.getPercentage() >= 80) {

            System.out.println("Performance  : Excellent!");

        } else if (player.getPercentage() >= 60) {

            System.out.println("Performance  : Good!");

        } else if (player.getPercentage() >= 40) {

            System.out.println("Performance  : Needs Improvement");

        } else {

            System.out.println("Performance  : Keep Practicing!");
        }

        System.out.println("================================");
    }
}

// =========================
// Main Class
// =========================
public class CodeQuest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       CODEQUEST");
        System.out.println(" Java Programming Quiz Game");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        Player player = new Player(name);

        Quiz quiz = new Quiz();

        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Start Quiz");
            System.out.println("2. About Project");
            System.out.println("3. Exit");
            System.out.println("===============================");

            try {

                System.out.print("Enter choice: ");
                int choice =
                        Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:

                        quiz.startQuiz(player, 5);
                        break;

                    case 2:

                        showAbout();
                        break;

                    case 3:

                        running = false;
                        System.out.println(
                                "\nThank you for playing CodeQuest!"
                        );
                        break;

                    default:

                        System.out.println(
                                "Invalid choice!"
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }

        scanner.close();
    }

    // =========================
    // About Project
    // =========================
    public static void showAbout() {

        System.out.println("\n================================");
        System.out.println("          ABOUT CODEQUEST");
        System.out.println("================================");
        System.out.println(
                "CodeQuest is a Java-based programming"
        );
        System.out.println(
                "quiz game designed to test basic"
        );
        System.out.println(
                "Java and OOP knowledge."
        );
        System.out.println("\nMain Concepts:");
        System.out.println("- Classes & Objects");
        System.out.println("- Encapsulation");
        System.out.println("- Inheritance");
        System.out.println("- Polymorphism");
        System.out.println("- ArrayList");
        System.out.println("- Exception Handling");
        System.out.println("- Random Questions");
        System.out.println("================================");
    }
}
