package zoot.arbre.expressions.arithmetics;

import zoot.arbre.expressions.Expression;

public class Divide extends Arithmetic {
    public Divide(Expression expression1, Expression expression2, int n) {
        super(expression1, expression2, n);
    }

    @Override
    public String toMIPS() { // todo add division_by_zero_error in mips
        return exp1.toMIPS() +
                """
                        # Division
                        sw $v0, ($sp)
                        add $sp, $sp, -4
                """ + exp2.toMIPS() + """
                            lw $t1, 4($sp)
                            add $sp, $sp, 4
                            beq $v0, $zero, division_by_zero_error
                            div $t1, $v0
                            mflo $v0
                    """;
    }
}

