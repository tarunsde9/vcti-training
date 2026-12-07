package ChainOfResponsibility;

public class AuthenticationMiddleware extends Middleware {
    @Override
    void function(String designation, String nationality, int age) {
        if(!designation.equalsIgnoreCase("citizen")) {
            System.out.println("Authentication Failed: You are not a citizen.");
        } else {
            System.out.println("Authentication Passed: Moving to next middleware.");
            if(next != null)
                next.function(designation, nationality, age);
        }
    }
}
