package zoot.arbre.expressions;

import zoot.arbre.BlocDInstructions;
import zoot.tds.TableDeSymboles;

public class AppelFonction extends Expression {
    private final String id;
    private final int type;

    public AppelFonction(String idf, BlocDInstructions bdi, int n) {
        super(n);
        id = idf;
        type = TableDeSymboles.getInstance().identifierFonction(id, getNoLigne()).getTypeSymbole();
    }

    public String getId() {
        return id;
    }

    @Override
    public void verifier() {
        TableDeSymboles.getInstance().identifierFonction(id, getNoLigne());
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
