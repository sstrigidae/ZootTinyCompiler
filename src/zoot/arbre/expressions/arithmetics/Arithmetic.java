package zoot.arbre.expressions.arithmetics;

import zoot.arbre.expressions.Binary;
import zoot.arbre.expressions.Expression;

public abstract class Arithmetic extends Binary {
    protected Arithmetic(Expression expression1, Expression expression2, int n) {
        super(expression1, expression2, n);
    }

    @Override
    public abstract String toMIPS();
}
