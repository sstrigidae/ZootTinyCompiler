package zoot.arbre.expressions;

import zoot.FabriqueDEtiquettes;
import zoot.analyse.CodesLexicaux;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;

public class Variable extends Expression {
    private final String id;
    private int type = -1;
    private final int nbBloc;

    public Variable(String idf, int nbBloc, int n) {
        super(n);
        id = idf;
        this.nbBloc = nbBloc;
    }

    public String getId() {
        return id;
    }

    @Override
    public void verifier() {
        TableDeSymboles.getInstance().identifier(id, nbBloc, getNoLigne());
    }

    @Override
    public String toMIPS() {
        int decalage = -1;
        try {
            decalage = TableDeSymboles.getInstance().getDecalage(id, nbBloc, getNoLigne());
        } catch (AnalyseSemantiqueException e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        var symbole = TableDeSymboles.getInstance().identifier(id, nbBloc, getNoLigne());
        String baseRegister = symbole.isLocal() ? "$s7" : "$s3";
        return String.format("""
                    # Variable %s
                    lw $v0, %d(%s)
            """, this.id, -decalage, baseRegister);
    }

    @Override
    public String outputMips() {
        switch (getType()) {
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
        try {
            if (type == -1) {
                type = TableDeSymboles.getInstance().identifier(id, nbBloc, getNoLigne()).getTypeSymbole();
            }
        } catch (AnalyseSemantiqueException e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        return type;
    }

    @Override
    public int getNombreDePlaces() {
        return 1;
    }
}
