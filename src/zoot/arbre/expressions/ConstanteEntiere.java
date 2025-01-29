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
    public String outputMips(){
        return ("""
                        # Afficher entier
                        move $a0, $v0
                        li $v0, 1
                        syscall
                    """);
    }

    @Override
    public int getType() {
        return CodesLexicaux.ENTIER;
    }
}
