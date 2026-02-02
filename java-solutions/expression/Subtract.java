package expression;

public class Subtract extends BinaryOperation{
    public Subtract(IExpression a, IExpression b) {
        super(a, b, "-");
    }

    @Override
    protected int apply(int a, int b) {
        return a - b;
    }
}
