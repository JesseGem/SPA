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

    }
}
