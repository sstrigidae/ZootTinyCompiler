package zoot.arbre.expressions;

import zoot.FabriqueDEtiquettes;
import zoot.analyse.CodesLexicaux;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;

public class Variable extends Expression {
    private final String id;
    private final int type;

    public Variable(String idf, int n) {
        super(n);
        id = idf;
        type = TableDeSymboles.getInstance().identifier(id, getNoLigne()).getTypeSymbole();
    }

    public String getId() {
        return id;
    }

    @Override
    public void verifier() {
        TableDeSymboles.getInstance().identifier(id, getNoLigne());
    }

    @Override
    public String toMIPS() {
        return String.format("""
                    # Variable %s
                    lw $v0, -%d($s7)
            """, this.id, TableDeSymboles.getInstance().getDecalage(id, getNoLigne()));
    }

    @Override
    public String outputMips() {
        switch (type) {
            case CodesLexicaux.ENTIER -> {
                return """
                            # Affichage de l'entier
                            move $a0, $v0
                            li $v0, 1
                            syscall
                    """;
            }
            case CodesLexicaux.BOOLEEN -> {
                int etiquette = FabriqueDEtiquettes.nouvelleEtiquetteAppelBooleen();
                return String.format("""
                            # Affichage du booleen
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
            default -> throw new AnalyseSemantiqueException("Type de variable inconnu", getNoLigne());
        }
    }

    @Override
    public int getType() {
        return type;
    }
}
