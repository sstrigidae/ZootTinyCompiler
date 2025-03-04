package zoot.arbre.instructions;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;

public class Retourner extends Instruction {
    protected Expression exp;

    public Retourner(Expression e, int n) {
        super(n);
        exp = e;

//        TableDeSymboles tds = TableDeSymboles.getInstance();
//        if (!tds.isInFunction()) {
//            throw new AnalyseSemantiqueException("Appel à l'instruction retourner en dehors du corps de la fonction", n);
//        }
//        tds.setHasReturn(true);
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
        return "\t#Retourner\n" +
                exp.toMIPS() +
                "\tjr $ra\n";
    }
}
