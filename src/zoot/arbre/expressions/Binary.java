package zoot.arbre.expressions;

import zoot.analyse.CodesLexicaux;
import zoot.exceptions.AnalyseSemantiqueException;

public abstract class Binary extends Expression {
    protected Expression exp1;
    protected Expression exp2;
    protected Type type;

    protected Binary(Expression expression1, Expression expression2, Type type, int n) {
        super(n);
        this.exp1 = expression1;
        this.exp2 = expression2;
        this.type = type;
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

        if(type == Type.ARITHMETIC) {
            if (exp1.getType() != CodesLexicaux.ENTIER || exp2.getType() != CodesLexicaux.ENTIER) {
                throw new AnalyseSemantiqueException("Operands must be integers for arithmetic operations", getNoLigne()
                );
            }
        }
    }

    @Override
    public abstract String toMIPS();
}
