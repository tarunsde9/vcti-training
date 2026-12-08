import java.util.Scanner;

class InvalidInputException extends Exception {
    public InvalidInputException() {
        super("Invalid Input: You entered a non-positive number.");
    }
}
