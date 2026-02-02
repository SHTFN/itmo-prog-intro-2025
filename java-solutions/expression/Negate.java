package expression;

import java.util.List;

public class Negate implements IExpression {
    private final IExpression expression;

    public Negate(IExpression expression) {
        this.expression = expression;
    }

    @Override
    public int evaluate(int v) {
        return -expression.evaluate(v);
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return -expression.evaluate(x, y, z);
    }

    @Override
    public int evaluate(List<Integer> variables) {
        return -expression.evaluate(variables);
    }

    @Override
    public String toString() {
        return "-(" + expression.toString() + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj instanceof Negate) {
            Negate other = (Negate) obj;
            return this.expression == other.expression;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return expression.hashCode();
    }
}
