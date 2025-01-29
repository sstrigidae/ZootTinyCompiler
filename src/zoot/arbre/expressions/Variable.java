package zoot.arbre.expressions;

import zoot.tds.TableDeSymboles;

public class Variable extends Expression {
    private final String id;

    public Variable(String idf, int n) {
        super(n);
        id = idf;
    }

    public String getId() {
        return id;
    }

    @Override
    public void verifier() {
        TableDeSymboles.getInstance().identifier(id, getNoLigne());
    }

    @Override
    public String toMIPS() {
        throw new UnsupportedOperationException("fonction toMIPS non définie");
    }

    @Override
    public String outputMips() {
        throw new UnsupportedOperationException("fonction outputMips non définie");
    }

    @Override
    public int getType() {
        return TableDeSymboles.getInstance().identifier(id, getNoLigne()).getTypeSymbole();
    }
}
