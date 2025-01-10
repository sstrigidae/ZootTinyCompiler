package zoot.tds;

import zoot.arbre.expressions.ConstanteChaine;
import java.util.ArrayList;

public class TableDeSymboles {
    static final TableDeSymboles instance = new TableDeSymboles(); // singleton pattern
    protected ArrayList<ConstanteChaine> cstChaine = new ArrayList<ConstanteChaine>();

    TableDeSymboles() {
    }

    public static TableDeSymboles getInstance() {
        return instance;
    }

    public void ajouterCsteChaine(ConstanteChaine c) {
        cstChaine.add(c);
    }

    public String toMIPSSegmentData() { // appelez cette fonctions pendant la génération du segment .data dans Programme.toMIPS()
        StringBuilder sb = new StringBuilder("");
        for (ConstanteChaine c : cstChaine)
            sb.append(c.toMIPSSegmentData());
        return sb.toString();
    }
}

