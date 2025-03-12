package zoot.arbre.instructions;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;

public class Retourner extends Instruction {
    protected Expression exp;

    public Retourner(Expression e, int n) {
        super(n);
        exp = e;
    }

    public int getTypeExpression() {
        return exp.getType();
    }

    @Override
    public void verifier() {
        exp.verifier();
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
                "\tlw $ra, 4($sp)\n" +
                "\taddi $sp, $sp, 8\n" +
                "\tjr $ra\n";
    }

    @Override
    public String getTypeInstruction() {
        return "retourner";
    }
}
