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
    public int getType() {
        return CodesLexicaux.BOOLEEN;
    }

    @Override
    public void verifier() {
    }

    @Override
    public String toMIPS() {
        String valeurStr = valeur ? "vrai" : "faux";
        int valeur = getValeur() ? 1 : 0;
        return String.format("""
                    # Constante Booléenne %s
                    li $v0, %s
                """, valeurStr, valeur);
    }

    @Override
    public String outputMips() {
        return "";
    }
}
