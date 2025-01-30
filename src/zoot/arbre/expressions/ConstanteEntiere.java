package zoot.arbre.expressions;

import zoot.analyse.CodesLexicaux;

public class ConstanteEntiere extends Constante {
    public ConstanteEntiere(String texte, int n) {
        super(texte, n);
    }

    @Override
    public String toMIPS() {
        return String.format("""
                        # Constante Entière %s
                        li $v0, %s
                """, this.cste, this.cste);
    }

    @Override
    public int getCodeAffichageMips() {
        return 1;
    }

    @Override
    public int getType() {
        return CodesLexicaux.ENTIER;
    }
}
