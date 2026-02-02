package expression;

public class Main {
    public static void main(String[] args) {
        IExpression exp = new Add(new Subtract(new Multiply(new Variable("x"),
                new Variable("y")), new Multiply(new Const(2),
                new Variable("z"))), new Const(1));
        System.out.println(exp.evaluate(1, 2, 3));
    }
}