package Interpreter;

public class Context {
    private String input;
    private int position;

    public Context(String input) {
        this.input = input;
        this.position = 0;
    }

    public AbstractExpression parse() {
        AbstractExpression expression = parseExpression();
        skipWhitespace();

        if (position != input.length()) {
            throw new IllegalArgumentException(
                    "Unexpected character: " + input.charAt(position)
            );
        }

        return expression;
    }

    // Handles addition and subtraction
    private AbstractExpression parseExpression() {
        AbstractExpression left = parseTerm();

        while (true) {
            skipWhitespace();

            if (match('+')) {
                AbstractExpression right = parseTerm();
                left = new AddExpression(left, right);
            } else if (match('-')) {
                AbstractExpression right = parseTerm();
                left = new SubtractExpression(left, right);
            } else {
                break;
            }
        }

        return left;
    }

    // Handles multiplication and division
    private AbstractExpression parseTerm() {
        AbstractExpression left = parseFactor();

        while (true) {
            skipWhitespace();

            if (match('*')) {
                AbstractExpression right = parseFactor();
                left = new MultiplyExpression(left, right);
            } else if (match('/')) {
                AbstractExpression right = parseFactor();
                left = new DivideExpression(left, right);
            } else {
                break;
            }
        }

        return left;
    }

    // Handles numbers and parentheses
    private AbstractExpression parseFactor() {
        skipWhitespace();

        if (match('(')) {
            AbstractExpression expression = parseExpression();

            skipWhitespace();

            if (!match(')')) {
                throw new IllegalArgumentException(
                        "Missing closing parenthesis."
                );
            }

            return expression;
        }

        int start = position;

        while (position < input.length()
                && Character.isDigit(input.charAt(position))) {
            position++;
        }

        if (start == position) {
            throw new IllegalArgumentException(
                    "Expected an integer at position " + position
            );
        }

        int number = Integer.parseInt(input.substring(start, position));

        return new NumberExpression(number);
    }

    private boolean match(char expected) {
        if (position < input.length()
                && input.charAt(position) == expected) {
            position++;
            return true;
        }

        return false;
    }

    private void skipWhitespace() {
        while (position < input.length()
                && Character.isWhitespace(input.charAt(position))) {
            position++;
        }
    }
}
