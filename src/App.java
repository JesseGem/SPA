import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        // Instantiating Scanner class
        Scanner scanner = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your ID: ");
        int id = scanner.nextInt();
        System.out.print("Enter your class: ");
        String className = scanner.next();
        System.out.print("Enter your grades: ");
        double grades = scanner.nextDouble();
        System.out.print("Enter your attendance percentage: ");
        double attendance = scanner.nextDouble();

        // Instantiating Logic class
        Logic logic = new Logic();
        String performance = logic.analyzePerformance(grades, attendance);
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + id);   
        System.out.println("Class: " + className);
        System.out.println("Performance: " + performance);
        scanner.close();

        // Validating input
        if (grades < 0 || grades > 100 || attendance < 0 || attendance > 100) {
            System.out.println("Invalid input. Grades and attendance must be between 0 and 100.");
            return;
        }
    }

    public static double getValidatedDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // discard bad input
            }
        }
    }
}
