package zoot.arbre.expressions.comparison;

import zoot.FabriqueDEtiquettes;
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

    @Override
    public String outputMips() {
        int etiquette = FabriqueDEtiquettes.nouvelleEtiquetteAppelBooleen();
        return String.format("""
                        # Affichage de l'expression booleen
                        beqz $v0, faux%d
                        la $a0, booleenVrai
                        j finEcritureBooleen%d
                faux%d:
                        la $a0, booleenFaux
                finEcritureBooleen%d:
                        li $v0, 4
                        syscall
                """, etiquette, etiquette, etiquette, etiquette);
    }
}
