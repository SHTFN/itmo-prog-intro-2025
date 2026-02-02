package expression.parser;

import expression.*;
import expression.parser.Operations.*;

import java.util.List;

public class ExpressionParser implements ListParser {
    public static ListExpression parse(final String source) {
        return parse(new StringSource(source));
    }

    public static ListExpression parse(final CharSource source) {
        return new Parser(source).parseExpression();
    }

    @Override
    public ListExpression parse(final String expression, final List<String> variables) {
        return parse(new StringSource(expression));
    }

    private static final class Parser extends BaseParser {
        public Parser(final CharSource source) {
            super(source);
        }

        public IExpression parseExpression() {
            final IExpression result = parseAddSub();
            skipWhitespace();
            if (eof()) {
                return result;
            }
            throw error("End of Expression expected");
        }

        private IExpression parseAddSub() {
            IExpression a = parseMultDiv();

            while (true) {
                skipWhitespace();
                if (take('+')) {
                    IExpression b = parseMultDiv();
                    a = new Add(a, b);
                } else if (take('-')) {
                    IExpression b = parseMultDiv();
                    a = new Subtract(a, b);
                } else {
                    break;
                }
            }

            return a;
        }

        private IExpression parseMultDiv() {
            IExpression a = parseUnary();

            while (true) {
                skipWhitespace();
                if (take('*')) {
                    IExpression b = parseUnary();
                    a = new Multiply(a, b);
                } else if (take('/')) {
                    IExpression b = parseUnary();
                    a = new Divide(a, b);
                } else {
                    break;
                }
            }

            return a;
        }

        private IExpression parseUnary() {
            skipWhitespace();

            if (take('-')) {
                if (between('0', '9')) {
                    return parseConst("-");
                }
                return new Negate(parseUnary());
            }

            if (take('f')) {
                expect("loor");
                return new Floor(parseUnary());
            }

            if (take('c')) {
                expect("eiling");
                return new Ceil(parseUnary());
            }

            return parsePrimary();
        }

        private IExpression parsePrimary() {
            skipWhitespace();

            if (take('(')) {
                IExpression exp = parseAddSub();
                skipWhitespace();
                expect(')');
                return exp;
            }

            if (take('$')) {
                return parseVariable();
            }

            if (between('0', '9')) {
                return parseConst("");
            }

            throw error("Expected const, variable or `(`. Actually: `" + peek() + "`");
        }

        private IExpression parseConst(String prefix) {
            StringBuilder sb = new StringBuilder(prefix);
            takeInteger(sb);

            try {
                int value = Integer.parseInt(sb.toString());
                return new Const(value);
            } catch (NumberFormatException e) {
                throw error("Illegal number format: " + sb);
            }
        }

        private IExpression parseVariable() {
            StringBuilder sb = new StringBuilder("$");

            if (between('0', '9')) {
                takeDigits(sb);
                return new Variable(sb.toString());
            } else {
                throw error("Invalid name of variable: " + peek());
            }
        }

        private void takeInteger(final StringBuilder sb) {
            if (take('-')) {
                sb.append('-');
            }
            if (take('0')) {
                sb.append('0');
            } else if (between('1', '9')) {
                takeDigits(sb);
            } else {
                throw error("Invalid number: " + sb.toString());
            }
        }

        private void takeDigits(final StringBuilder sb) {
            while (between('0', '9')) {
                sb.append(take());
            }
        }

        private void skipWhitespace() {
            while (Character.isWhitespace(peek())) {
                take();
            }
        }
    }
}