package zoot.arbre.instructions;

import zoot.arbre.expressions.*;

public class Ecrire extends Instruction {
    protected Expression exp;

    public Ecrire(Expression e, int n) {
        super(n);
        exp = e;
    }

    @Override
    public void verifier() {
        throw new UnsupportedOperationException("fonction verifier non définie");
    }

    @Override
    public String toMIPS() {
        throw new UnsupportedOperationException("fonction toMips non définie");
    }
}
