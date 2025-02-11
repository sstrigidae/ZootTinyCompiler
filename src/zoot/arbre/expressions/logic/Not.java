package zoot.arbre.expressions.logic;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.Expression;
import zoot.arbre.expressions.Unary;
import zoot.exceptions.AnalyseSemantiqueException;

public class Not extends Unary {
    private Expression exp;

    public Not(Expression expression, int n) {
        super(expression, n);
        this.exp = expression;
    }
    @Override
    public void verifier() {
        super.verifier();
        if (exp.getType() == CodesLexicaux.ENTIER) {
            throw new AnalyseSemantiqueException("Opérande est un entier", getNoLigne());
        }
    }

    @Override
    public String toMIPS() {
        return exp.toMIPS() +
                """
                        # Not
                        seq $v0, $v0, $zero
                """;
    }
}