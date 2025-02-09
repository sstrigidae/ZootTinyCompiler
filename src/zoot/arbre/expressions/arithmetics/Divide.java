package zoot.arbre.expressions.arithmetics;

import zoot.arbre.expressions.Expression;
import zoot.arbre.expressions.Type;

public class Divide extends Arithmetic {
    public Divide(Expression expression1, Expression expression2, Type type, int n) {
        super(expression1, expression2, type, n);
    }

    @Override
    public String toMIPS() {
        return exp1.toMIPS() +
                "sw $v0, ($sp)\n" +
                "addiu $sp, $sp, -4\n" +
                exp2.toMIPS() +
                "lw $t1, 4($sp)\n" +
                "addiu $sp, $sp, 4\n" +
                "beq $v0, $zero, division_by_zero_error\n" +
                "div $t1, $v0\n" +
                "mflo $v0\n";
    }
}

