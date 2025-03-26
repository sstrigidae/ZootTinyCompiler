package zoot.arbre.expressions;

public abstract class Unary extends Expression {
    private final Expression exp;

    public Unary(Expression expression, int n) {
        super(n);
        this.exp = expression;
    }


    @Override
    public abstract int getType();


    @Override
    public void verifier() {
        this.exp.verifier();
    }

    @Override
    public abstract String toMIPS();

    @Override
    public int getNombreDePlaces() {
        return this.exp.getNombreDePlaces();
    }
}