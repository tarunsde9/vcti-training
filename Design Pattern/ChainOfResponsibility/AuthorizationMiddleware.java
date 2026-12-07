package ChainOfResponsibility;

public class AuthorizationMiddleware extends Middleware {
    @Override
    void function(String designation, String nationality, int age) {
        if(!nationality.equalsIgnoreCase("indian")) {
            System.out.println("Authorization Failed: You are not an Indian.");
        } else {
            System.out.println("Authorization Passed: Moving to next middleware.");
            if(next != null)
                next.function(designation, nationality, age);
        }
    }
}
