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
    public void verifier() {
        exp1.verifier();
        exp2.verifier();
    }

    @Override
    public abstract String toMIPS();

    @Override
    public int getNombreDePlaces() {
        int exp1Ersh = exp1.getNombreDePlaces();
        int exp2Ersh = exp2.getNombreDePlaces();
        if (exp1Ersh == exp2Ersh) {
            return exp1Ersh + 1;
        }
        return Math.max(exp1Ersh, exp2Ersh);
    }
}
