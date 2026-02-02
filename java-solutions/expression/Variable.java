package expression;

import java.util.List;

public class Variable implements IExpression {
    private String name = "";
    private int index;

    public Variable(String variableLetter) {
        this.name = variableLetter;
        this.index = extractIndex(variableLetter);
    }

    public Variable(int index) {
        this.name = "$" + index;
        this.index = index;
    }

    private int extractIndex(String variableNumber) {
        if (name.startsWith("$")) {
            try {
                return Integer.parseInt(name.substring(1));
            } catch (NumberFormatException e) {
                return -1;
            }
        }
        return -1;
    }

    @Override
    public int evaluate(int value) {
        return value;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        switch (name) {
            case "x" -> {return x;}
            case "y" -> {return y;}
            case "z" -> {return z;}
            default -> throw new IllegalArgumentException("Unknown variable");
        }
    }

    @Override
    public int evaluate(List<Integer> variables) {
        return variables.get(index);
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj instanceof Variable) {
            Variable other = (Variable) obj;
            return this.name.equals(other.name);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
