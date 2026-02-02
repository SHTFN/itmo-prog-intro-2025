package expression;

public class Add extends BinaryOperation{
    public Add(IExpression a, IExpression b) {
        super(a, b, "+");
    }

    @Override
    protected int apply(int a, int b) {
        return a + b;
    }
}
