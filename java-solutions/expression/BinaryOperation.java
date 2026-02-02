package expression;

import java.util.List;

public abstract class BinaryOperation implements IExpression {
    protected final IExpression a;
    protected final IExpression b;
    protected final String operationSymbol;

    public BinaryOperation(IExpression a, IExpression b, String operationSymbol) {
        this.a = a;
        this.b = b;
        this.operationSymbol = operationSymbol;
    }

    protected abstract int apply(int a, int b);

    @Override
    public int evaluate(int value) {
        return apply(a.evaluate(value), b.evaluate(value));
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return apply(a.evaluate(x, y, z), b.evaluate(x, y, z));
    }

    @Override
    public int evaluate(List<Integer> variables) {
        return apply(a.evaluate(variables), b.evaluate(variables));
    }

    @Override
    public String toString() {
        return String.format("(%s %s %s)", a.toString(), operationSymbol, b.toString());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj != null && this.getClass() == obj.getClass()) {
            BinaryOperation other = (BinaryOperation) obj;
            return this.a.equals(other.a)
                    && this.b.equals(other.b)
                    && this.operationSymbol.equals(other.operationSymbol);
        }
        return false;
    }

    @Override
    public int hashCode() {
        int result = a.hashCode();
        result = 31 * result + b.hashCode();
        result = 31 * result + getClass().hashCode();
        return result;
    }
}
