package zoot.arbre.expressions.arithmetics;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.Expression;
import zoot.arbre.expressions.Unary;
import zoot.exceptions.AnalyseSemantiqueException;

public class UnaryMinus extends Unary {
    private final Expression exp;

    public UnaryMinus(Expression exp, int n) {
        super(exp, n);
        this.exp = exp;
    }

    @Override
    public void verifier() {
        exp.verifier();
        if (exp.getType() != CodesLexicaux.ENTIER) {
            throw new AnalyseSemantiqueException("L'opérande n'est pas un entier", getNoLigne());
        }
    }
    @Override
    public int getType() {
        return CodesLexicaux.ENTIER;
    }


    @Override
    public String outputMips() {
        return """
                    # Affichage de resultat de l'expression entier
                    move $a0, $v0
                    li $v0, 1
                    syscall
            """;
    }

    @Override
    public String toMIPS() {
        return exp.toMIPS() +
                "\t# Unary minus\n" +
                "\tneg $v0, $v0\n";
    }
}