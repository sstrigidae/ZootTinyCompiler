package zoot.arbre.instructions;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.symboles.Type;

public class Retourner extends Instruction {
    protected Expression exp;

    public Retourner(Expression e, int n) {
        super(n);
        exp = e;
    }

    public void verifierType(int type) throws AnalyseSemantiqueException {
        if (exp.getType() != type) {
            throw new AnalyseSemantiqueException("Le type de retour est differente de type de Fonction", noLigne);
        }
    }

    @Override
    public void verifier() {
        if (exp.getType() != CodesLexicaux.BOOLEEN
                && exp.getType() != CodesLexicaux.ENTIER
                && exp.getType() != CodesLexicaux.CSTCHAINE) {
            throw new AnalyseSemantiqueException("Ce type n'est pas supporté par l'instruction Retourner", getNoLigne());
        }
    }

    @Override
    public String toMIPS() {
        return "";
    }

    @Override
    public String getTypeInstruction() {
        return "Retourner";
    }
}
