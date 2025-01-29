package zoot.arbre.expressions;

import zoot.analyse.CodesLexicaux;

public class Booleen extends Expression {
    private final boolean valeur;

    public Booleen(boolean valeur, int n) {
        super(n);
        this.valeur = valeur;
    }

    public boolean getValeur() {
        return valeur;
    }

    @Override
    public String outputMips() {
        return "";
    }

    @Override
    public int getType() {
        return CodesLexicaux.BOOLEEN;
    }

    @Override
    public void verifier() {

    }

    @Override
    public String toMIPS() {
        throw new UnsupportedOperationException("fonction toMIPS non définie");
    }
}
