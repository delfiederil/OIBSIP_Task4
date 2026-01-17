import service.AuthService;
import service.ExamService;
import util.InputUtil;
public class Main {
    public static void main(String[] args) {
        AuthService authService = new AuthService();
        ExamService examService = new ExamService(authService);
        while (true) {
            System.out.println("\n========================================");
            System.out.println("      OASIS INFOBYTE - TASK 4");
            System.out.println("        ONLINE EXAMINATION SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Login");
            System.out.println("2. Update Profile");
            System.out.println("3. Start Exam");
            System.out.println("4. Logout");
            System.out.println("5. Exit");
            int choice = InputUtil.getInt("Enter your choice: ");
            switch (choice) {
                case 1 -> authService.login();
                case 2 -> authService.updateProfile();
                case 3 -> examService.startExam();
                case 4 -> authService.logout();
                case 5 -> {
                    System.out.println("Thank you for using Online Examination System!");
                    System.exit(0);
                }
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
