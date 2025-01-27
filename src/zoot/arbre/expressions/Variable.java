package zoot.arbre.expressions;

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
        throw new UnsupportedOperationException("fonction verifier non définie");
    }

    @Override
    public String toMIPS() {
        throw new UnsupportedOperationException("fonction toMIPS non définie");
    }

    @Override
    public String outputMips() {
        throw new UnsupportedOperationException("fonction outputMips non définie");
    }
}
