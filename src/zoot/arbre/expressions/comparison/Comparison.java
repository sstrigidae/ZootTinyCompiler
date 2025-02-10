package zoot.arbre.expressions.comparison;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.Binary;
import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;

public abstract class Comparison extends Binary {
    protected Comparison(Expression expression1, Expression expression2, int n) {
        super(expression1, expression2, n);
    }

    @Override
    public void verifier()throws AnalyseSemantiqueException {
        super.verifier();
        if (exp1.getType() != exp2.getType()) {
            throw new AnalyseSemantiqueException("Les deux opérandes ne sont pas de même type", getNoLigne());
        }
    }

    @Override
    public abstract String toMIPS();

    @Override
    public int getType(){
        return CodesLexicaux.BOOLEEN;
    }
}
