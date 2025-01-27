package zoot.arbre.instructions;

import zoot.arbre.expressions.Expression;

public class Affectation extends Instruction{
    protected Expression exp;
    private String id;
    private int decalage;

    public Affectation(String idf, Expression e, int n) {
        super(n);
        id = idf;
        exp = e;
    }

    @Override
    public void verifier() {
        throw new UnsupportedOperationException("fonction verifier non définie");
    }

    @Override
    public String toMIPS() {
        throw new UnsupportedOperationException("fonction toMIPS non définie");
    }
}
