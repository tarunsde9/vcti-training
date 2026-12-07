package Interpreter;

public class Main {
    public static void main(String[] args) {

        String[] expressions = {
                "10 + 5",
                "10 + 5 * 2",
                "(10 + 5) * 2",
                "20 / 5 - 2",
                "10 - 3 * 2 + 4"
        };

        for (String input : expressions) {
            Context context = new Context(input);

            AbstractExpression expression = context.parse();

            System.out.println(
                    input + " = " + expression.interpret()
            );
        }
    }
}
