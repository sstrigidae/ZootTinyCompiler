package zoot.arbre.expressions;

import zoot.arbre.BlocDInstructions;
import zoot.tds.TableDeSymboles;

public class Fonction extends Expression {
    private final BlocDInstructions blocDInstructions;
    private final String id;
    private final int type;

    public Fonction(String idf, BlocDInstructions bdi, int n) {
        super(n);
        blocDInstructions = bdi;
        id = idf;
        type = TableDeSymboles.getInstance().identifierFonction(id, getNoLigne()).getTypeSymbole();
    }

    public String getId() {
        return id;
    }

    @Override
    public void verifier() {
        TableDeSymboles.getInstance().identifierFonction(id, getNoLigne());
        blocDInstructions.verifier();
        blocDInstructions.verifierRetour(type);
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
