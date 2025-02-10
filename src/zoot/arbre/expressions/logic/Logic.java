package zoot.arbre.expressions.logic;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.Binary;
import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;

public abstract class Logic extends Binary {
    protected Logic(Expression expression1, Expression expression2, int n) {
        super(expression1, expression2, n);
    }

    @Override
    public void verifier() throws AnalyseSemantiqueException {
        super.verifier();
        if ((exp1.getType() != CodesLexicaux.BOOLEEN) && (exp2.getType() != CodesLexicaux.BOOLEEN)) {
            throw new AnalyseSemantiqueException("Les deux opérandes sont non-booléen", getNoLigne());
        } else if (exp1.getType() != CodesLexicaux.BOOLEEN) {
            throw new AnalyseSemantiqueException("Le premier opérande est non-booléen", getNoLigne());
        } else if (exp2.getType() != CodesLexicaux.BOOLEEN) {
            throw new AnalyseSemantiqueException("Le deuxième opérande est non-booléen", getNoLigne());
        }
    }

    @Override
    public abstract String toMIPS();

    @Override
    public int getType(){
        return CodesLexicaux.BOOLEEN;
    }
}
