package zoot.arbre.expressions;

import zoot.analyse.CodesLexicaux;
import zoot.exceptions.AnalyseSemantiqueException;

public abstract class Binary extends Expression {
    protected Expression exp1;
    protected Expression exp2;
    protected Type type;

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
    public int getType() {
        if(type == Type.ARITHMETIC) {
            return CodesLexicaux.ENTIER;
        }
        return 0;
    }

    @Override
    public void verifier() {
        exp1.verifier();
        exp2.verifier();

        if (type == Type.ARITHMETIC) {
            if (exp1.type != Type.ARITHMETIC || exp2.type != Type.ARITHMETIC){
                throw new AnalyseSemantiqueException("error", this.getNoLigne()); // todo error message
            }
        }
    }

    @Override
    public abstract String toMIPS();
}
