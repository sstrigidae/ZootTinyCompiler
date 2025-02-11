package zoot.arbre.expressions.comparison;

import zoot.arbre.expressions.Expression;

public class MoreEqual extends Comparison{
    public MoreEqual(Expression expression1, Expression expression2, int n) {
        super(expression1, expression2, n);
    }

    @Override
    public String toMIPS() {
        return exp1.toMIPS() +
                """
                        sw $v0, ($sp)
                        add $sp, $sp, -4
                """ + exp2.toMIPS() +
                """
                        lw $t1, 4($sp)
                        add $sp, $sp, 4
                        slt $v0, $t1, $v0
                        xori $v0, $v0, 1
                """;
    }
}
