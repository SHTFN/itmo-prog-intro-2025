package expression;

import java.util.List;

public class Floor implements IExpression {
    private IExpression expression;

    public Floor(IExpression value) {
        this.expression = value;
    }

    @Override
    public int evaluate(int x) {
        int value = expression.evaluate(x);
        return floor(value);
    }

    @Override
    public int evaluate(List<Integer> variables) {
        int value = expression.evaluate(variables);
        return floor(value);
    }

    @Override
    public int evaluate(int x, int y, int z) {
        int value = expression.evaluate(x, y, z);
        return floor(value);
    }

    private static int floor(int value) {
        if (value % 1000 == 0) {
            return value;
        }

        if (value < 0) {
            return value / 1000 * 1000 - 1000;
        }

        return value / 1000 * 1000;
    }

    @Override
    public String toString() {
        return "floor(" + expression.toString() + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj instanceof Floor) {
            Floor other = (Floor) obj;
            return this.expression == other.expression;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return expression.hashCode();
    }
}
