package Interpreter;

public class NumberExpression implements AbstractExpression {
    private int num;

    public NumberExpression(int num) {
        this.num = num;
    }

    @Override
    public int interpret() {
        return num;
    }
}
