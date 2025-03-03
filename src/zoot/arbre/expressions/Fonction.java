package zoot.arbre.expressions;

import zoot.tds.TableDeSymboles;

public class Fonction extends Expression {
    private final String id;
    private final int type;

    public Fonction(String idf, int n) {
        super(n);
        id = idf;
        type = TableDeSymboles.getInstance().identifier(id, getNoLigne()).getTypeSymbole();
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
        return "";
    }

    @Override
    public String outputMips() {
        return "";
    }

    @Override
    public int getType() {
        return type;
    }
}
