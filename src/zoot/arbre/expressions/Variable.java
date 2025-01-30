package zoot.arbre.expressions;

import zoot.tds.TableDeSymboles;

public class Variable extends Expression {
    private final String id;
    private int decalage;
    private final int type;

    public Variable(String idf, int n) {
        super(n);
        id = idf;
        type = TableDeSymboles.getInstance().identifier(id, getNoLigne()).getTypeSymbole();
    }

    public String getId() {
        return id;
    }

    @Override
    public void verifier() {
        decalage = TableDeSymboles.getInstance().getDecalage(id, getNoLigne());
    }

    @Override
    public String toMIPS() {
        return String.format("""
                # Variable %s
                lw $v0, -%d($s7)
            """, this.id, this.decalage);
    }

    @Override
    public String outputMips() {
        throw new UnsupportedOperationException("fonction outputMips non définie");
    }

    @Override
    public int getType() {
        return type;
    }
}
