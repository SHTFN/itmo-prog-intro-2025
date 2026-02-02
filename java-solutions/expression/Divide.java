package expression;

public class Divide extends BinaryOperation {
    public Divide(IExpression a, IExpression b) {
        super(a, b, "/");
    }

    protected int apply(int a, int b) {
        return a / b;
    }
}
