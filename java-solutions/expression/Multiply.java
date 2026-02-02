package expression;

public class Multiply extends BinaryOperation{
    public Multiply(IExpression a, IExpression b) {
        super(a, b, "*");
    }

    @Override
    protected int apply(int a, int b) {
        return a * b;
    }
}
