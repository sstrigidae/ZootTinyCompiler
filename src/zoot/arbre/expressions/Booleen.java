package zoot.arbre.expressions;

import zoot.FabriqueDEtiquettes;
import zoot.analyse.CodesLexicaux;

public class Booleen extends Expression {
    private final boolean valeur;

    public Booleen(boolean valeur, int n) {
        super(n);
        this.valeur = valeur;
    }

    public boolean getValeur() {
        return valeur;
    }


    @Override
    public int getType() {
        return CodesLexicaux.BOOLEEN;
    }

    @Override
    public void verifier() {}

    @Override
    public String toMIPS() {
        String valeurStr = valeur ? "vrai" : "faux";
        int valeur = getValeur() ? 1 : 0;
        return String.format("""
                        # Constante Booléenne %s
                        li $v0, %s
                """, valeurStr, valeur);
    }

    @Override
    public String outputMips() {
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

    @Override
    public String toString() {
        return valeur ? "vrai" : "faux";
    }

    @Override
    public int getNombreDePlaces() {
        return 0;
    }
}
