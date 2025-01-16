package zoot.arbre.expressions;

public abstract class Constante extends Expression {
    protected String cste;

    protected Constante(String texte, int n) {
        super(n);
        cste = texte;
    }

    @Override
    public void verifier() {
        throw new UnsupportedOperationException("fonction verifier non définie");
    }

    @Override
    public String toString() {
        return cste;
    }

    public abstract String outputMips();
}
