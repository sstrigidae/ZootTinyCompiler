package zoot.arbre.expressions.logic;

import zoot.FabriqueDEtiquettes;
import zoot.analyse.CodesLexicaux;
import zoot.arbre.expressions.Expression;
import zoot.arbre.expressions.Unary;
import zoot.exceptions.AnalyseSemantiqueException;

public class Not extends Unary {
    private final Expression exp;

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
    public int getType() {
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

    @Override
    public String toMIPS() {
        return exp.toMIPS() +
                """
                        # Not
                        seq $v0, $v0, $zero
                """;
    }
}