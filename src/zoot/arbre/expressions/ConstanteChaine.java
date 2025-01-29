package zoot.arbre.expressions;

import zoot.FabriqueDEtiquettes;
import zoot.analyse.CodesLexicaux;
import zoot.tds.TableDeSymboles;

public class ConstanteChaine extends Constante {
    protected String etiquetteMIPS;

    public ConstanteChaine(String texte, int n) {
        super(texte, n);
        etiquetteMIPS = FabriqueDEtiquettes.nouvelleEtiquette();
    }

    @Override
    public String toMIPS() {
        return String.format("""
                    # Constante Chaîne %s
                    la $v0, %s
                """, etiquetteMIPS, etiquetteMIPS);
    }

    @Override
    public String outputMips(){
        return ("""
                        # Afficher chaîne
                        move $a0, $v0
                        li $v0, 4
                        syscall
                    """);
    }

    @Override
    public int getType() {
        return CodesLexicaux.CSTCHAINE;
    }

    public String toMIPSSegmentData() { // appelez cette fonction à la génération du segment .data (dans .toMIPS() de la classe Programme)
        return String.format("%s: .asciiz \"%s\"\n",
            etiquetteMIPS,
            cste.replace("\\", "\\\\")
                .replace("\t", "\\t")
                .replace("\b", "\\b")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\f", "\\f")
                .replace("\'", "\\'")
                .replace("\"", "\\\""));
    }
}
