package zoot.arbre.expressions;

import zoot.FabriqueDEtiquettes;
import zoot.analyse.CodesLexicaux;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;

public class AppelFonction extends Expression {
    private final String id;
    private final int type;

    public AppelFonction(String idf, int n) {
        super(n);
        id = idf;
        type = TableDeSymboles.getInstance().identifierFonction(id, getNoLigne()).getTypeSymbole();
    }

    public String getId() {
        return id;
    }

    @Override
    public void verifier() {
        TableDeSymboles.getInstance().identifierFonction(id, getNoLigne());
    }

    @Override
    public String toMIPS() {
        return String.format("""
                    # Appel à %s
                    jal %s
            """, this.id, this.id);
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
            default -> throw new AnalyseSemantiqueException("Type inconnu", getNoLigne());
        }
    }

    @Override
    public int getType() {
        return type;
    }
}
