package ChainOfResponsibility;

public class ValidationMiddleware extends Middleware {
    @Override
    void function(String designation, String nationality, int age) {
        if(age < 18) {
            System.out.println("Validation Failed: You are a minor.");
        } else {
            System.out.println("Validation Passed: Moving to next middleware.");
            if(next != null)
                next.function(designation, nationality, age);
        }
    }
}
