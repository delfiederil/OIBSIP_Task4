package service;
import util.InputUtil;
public class ExamService {
    private AuthService authService;
    private TimerService timerService;
    private String[] questions = {
        "Which is not an OOP principle?\nA) Inheritance\nB) Encapsulation\nC) Compilation\nD) Polymorphism",
        "Which language is used for Android development?\nA) Python\nB) Java\nC) C++\nD) PHP",
        "Which keyword is used to create an object in Java?\nA) class\nB) object\nC) new\nD) create",
        "Which keyword is used to stop a loop?\nA) exit\nB) break\nC) stop\nD) end",
        "Which method is the entry point of a Java program?\nA) start()\nB) main()\nC) run()\nD) init()"
    };
    private char[] answers = {'C', 'B', 'C', 'B', 'B'};
    public ExamService(AuthService authService) {
        this.authService = authService;
        this.timerService = new TimerService(120); // 2 minutes timer
    }
    public void startExam() {
        if (!authService.isLoggedIn()) {
            System.out.println("Please login first to start the exam.");
            return;
        }
        System.out.println("\n================================");
        System.out.println("Online Examination Started");
        System.out.println("You have 2 minutes to complete the exam.");
        System.out.println("================================");
        timerService.startTimer();
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (timerService.isTimeUp()) {
                System.out.println("\nTime is up! Exam auto-submitted.");
                break;
            }
            System.out.println("\n--------------------------------");
            System.out.println("Question " + (i + 1) + ":");
            System.out.println(questions[i]);
            char userAnswer = InputUtil.getChar("Enter answer (A/B/C/D): ");
            if (Character.toUpperCase(userAnswer) == answers[i]) {
                score++;
            }
        }
        timerService.stopTimer();
        System.out.println("\n================================");
        System.out.println("Exam Completed Successfully!");
        System.out.println("Your Score: " + score + " / " + questions.length);
        System.out.println("================================");
    }
}
