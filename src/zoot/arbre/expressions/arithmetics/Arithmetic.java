package zoot.arbre.expressions.arithmetics;

import zoot.arbre.expressions.Binary;
import zoot.arbre.expressions.Expression;
import zoot.arbre.expressions.Type;

public abstract class Arithmetic extends Binary {
    protected Arithmetic(Expression expression1, Expression expression2, Type type, int n) {
        super(expression1, expression2, type, n);
    }

    @Override
    public abstract String toMIPS();
}
