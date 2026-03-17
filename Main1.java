import java.util.Scanner;

// Custom exception
class VoterException extends Exception {
    public VoterException(String message) {
        super(message);
    }
}

public class Main1 {

    // Method that may throw a custom exception
    static void checkAge(int age) throws VoterException {
        if (age < 21) {
            throw new VoterException("Not eligible to vote: Age " + age + " < 21");
        }
        System.out.println("Eligible to vote (Age " + age + ").");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        try {
            checkAge(age);  // may throw exception
        } catch (VoterException e) {
            System.out.println("VoterException caught: " + e.getMessage());
        }

        System.out.println("Program finished.");
        sc.close();
    }
}
