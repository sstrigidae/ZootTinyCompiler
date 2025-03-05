package zoot.arbre.instructions;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.*;
import zoot.exceptions.AnalyseSemantiqueException;

public class Ecrire extends Instruction {
    protected Expression exp;

    public Ecrire(Expression e, int n) {
        super(n);
        exp = e;
    }

    @Override
    public void verifier() {
        exp.verifier();
        if (exp.getType() != CodesLexicaux.BOOLEEN
                && exp.getType() != CodesLexicaux.ENTIER
                && exp.getType() != CodesLexicaux.CSTCHAINE) {
            throw new AnalyseSemantiqueException("Ce type n'est pas supporté par la fonctionn Ecrire", getNoLigne());
        }
    }

    @Override
    public String toMIPS() {
        return exp.toMIPS() + exp.outputMips();
    }

    @Override
    public String getTypeInstruction() {
        return "ecrire";
    }
}
