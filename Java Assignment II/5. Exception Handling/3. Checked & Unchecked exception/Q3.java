public class Q3 {
    public static void main(String[] args) {
        // checked exception
        try {
            ThrowException.throwException();
        } catch (CustomException e) {
            System.out.println(e.getMessage());
        }

        // unchecked exception
        try {
            System.out.println(5/0);
        } catch (ArithmeticException e) {
            System.out.println("Unchecked: " + e.getMessage());
        }
    }
}
