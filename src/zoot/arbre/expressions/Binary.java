package zoot.arbre.expressions;


public abstract class Binary extends Expression {
    protected Expression exp1;
    protected Expression exp2;

    protected Binary(Expression expression1, Expression expression2, int n) {
        super(n);
        this.exp1 = expression1;
        this.exp2 = expression2;
    }

    @Override
    public String outputMips() {
        return "";
    }

    @Override
    public void verifier() {
        exp1.verifier();
        exp2.verifier();
    }

    @Override
    public abstract String toMIPS();
}
