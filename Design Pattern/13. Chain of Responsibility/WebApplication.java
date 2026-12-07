package ChainOfResponsibility;

public class WebApplication {
    public static void main(String[] args) {
        AuthenticationMiddleware authenticate = new AuthenticationMiddleware();
        AuthorizationMiddleware authorize = new AuthorizationMiddleware();
        LoggingMiddleware log = new LoggingMiddleware();
        ValidationMiddleware validate = new ValidationMiddleware();

        authenticate.linkWith(authorize);
        authorize.linkWith(log);
        log.linkWith(validate);

        authenticate.function("citizen", "indian", 21);
        System.out.println();

        authenticate.function("animal", "indian", 5);
        System.out.println();

        authenticate.function("citizen", "american", 33);
        System.out.println();

        authenticate.function("citizen", "indian", 15);

    }
}
