package zoot.arbre.expressions;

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
    public void verifier() {
        throw new UnsupportedOperationException("fonction verifier non définie");
    }

    @Override
    public String toMIPS() {
        throw new UnsupportedOperationException("fonction toMIPS non définie");
    }
}
