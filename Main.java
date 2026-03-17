// Custom Exception class
class VoterException extends Exception {
    public VoterException(String message) {
        super(message);
    }
}

class Main {
    static void checkAge(int age) throws VoterException {
        if (age < 21) {
            // Throw custom exception with message
            throw new VoterException("Not eligible to vote: " + age + " is less than 21");
        } else {
            System.out.println("Eligible to vote (Age " + age + ").");
        }
    }

    public static void main(String[] args) {
        int age = 18; // You can change the age value

        try {
            checkAge(age);  // May throw exception
        } catch (VoterException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("End of Program");
    }
}
