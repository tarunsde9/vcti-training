package Interpreter;

public class DivideExpression implements AbstractExpression {
    private AbstractExpression left;
    private AbstractExpression right;

    public DivideExpression(AbstractExpression left, AbstractExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        int divisor = right.interpret();

        if (divisor == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }

        return left.interpret() / divisor;
    }
}
