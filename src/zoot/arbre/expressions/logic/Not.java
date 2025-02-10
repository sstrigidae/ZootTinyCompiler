package zoot.arbre.expressions.logic;

import zoot.arbre.expressions.Expression;

public class Not extends Logic { // todo fix NOT
    public Not(Expression expression1, Expression expression2, int n) {
        super(expression1, expression2, n);
    }

    @Override
    public String toMIPS() {
        return exp2.toMIPS() +  // Evaluate expression
                """
                        # Not
                        seq $v0, $v0, $zero
                """;
    }
}