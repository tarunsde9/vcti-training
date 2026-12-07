package Interpreter;

public class MultiplyExpression implements AbstractExpression {
    private AbstractExpression left;
    private AbstractExpression right;

    public MultiplyExpression(AbstractExpression left, AbstractExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() * right.interpret();
    }
}
