package zoot.arbre.expressions.arithmetics;

import zoot.arbre.expressions.Expression;

public class Plus extends Arithmetic {
    public Plus(Expression expression1, Expression expression2, int n) {
        super(expression1, expression2, n);
    }

    @Override
    public String toMIPS() {
        return exp1.toMIPS() +
                    """
                            # Addition
                            sw $v0, ($sp)
                            add $sp, $sp, -4
                    """ + exp2.toMIPS() + """
                            lw $t1, 4($sp)
                            add $sp, $sp, 4
                            add $v0, $t1, $v0
                    """;
    }
}
