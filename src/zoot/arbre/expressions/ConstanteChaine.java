package zoot.arbre.expressions;

import zoot.FabriqueDEtiquettes;

public class ConstanteChaine extends Constante {
    protected String etiquetteMIPS;

    public ConstanteChaine(String texte, int n) {
        super(texte, n);
        etiquetteMIPS = FabriqueDEtiquettes.nouvelleEtiquette();
    }

    @Override
    public String toMIPS() {
        return String.format("""
                la $v0, %s
                """, etiquetteMIPS);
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
