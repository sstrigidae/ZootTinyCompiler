package zoot.arbre.expressions.arithmetics;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.Binary;
import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;

public abstract class Arithmetic extends Binary {
    protected Arithmetic(Expression expression1, Expression expression2, int n) {
        super(expression1, expression2, n);
    }

    @Override
    public void verifier() throws AnalyseSemantiqueException {
        super.verifier();
        if ((exp1.getType() != CodesLexicaux.ENTIER) && (exp2.getType() != CodesLexicaux.ENTIER)) {
            throw new AnalyseSemantiqueException("Les deux opérandes ne sont pas des entiers", getNoLigne());
        } else if (exp1.getType() != CodesLexicaux.ENTIER) {
            throw new AnalyseSemantiqueException("Le premier opérande n'est pas un entier", getNoLigne());
        } else if (exp2.getType() != CodesLexicaux.ENTIER) {
            throw new AnalyseSemantiqueException("Le deuxième opérande n'est pas un entier", getNoLigne());
        }
    }

    @Override
    public abstract String toMIPS();

    @Override
    public int getType(){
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
}
