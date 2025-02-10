package zoot.arbre.expressions.logic;

import zoot.arbre.expressions.Expression;

public class Or extends Logic {
    public Or(Expression expression1, Expression expression2, int n) {
        super(expression1, expression2, n);
    }

    @Override
    public String toMIPS() {
        return exp1.toMIPS() +  // Evaluate first expression
                """
                        # Or
                        sw $v0, ($sp)
                        add $sp, $sp, -4
                """ + exp2.toMIPS() + """
                            lw $t1, 4($sp)
                            add $sp, $sp, 4
                            or $v0, $t1, $v0
                    """;
    }
}
