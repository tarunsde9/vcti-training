package ChainOfResponsibility;

public class LoggingMiddleware extends Middleware {
    @Override
    void function(String designation, String nationality, int age) {
        System.out.println("This is logging middleware.");
        System.out.println("Designation: " + designation);
        System.out.println("Nationality: " + nationality);
        System.out.println("Age: " + age);
        if(next != null)
            next.function(designation, nationality, age);
    }
}
