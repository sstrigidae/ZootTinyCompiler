package zoot.tds;

import zoot.arbre.expressions.ConstanteChaine;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.symboles.Symbole;
import zoot.tds.symboles.Type;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.HashMap;

public class TableDeSymboles {
    static final TableDeSymboles instance = new TableDeSymboles(); // singleton pattern
    protected ArrayList<ConstanteChaine> cstChaine = new ArrayList<ConstanteChaine>();
    protected HashMap<String, Symbole> variables = new HashMap<>();

    private TableDeSymboles() {}

    public static TableDeSymboles getInstance() {
        return instance;
    }

    public void ajouter(ConstanteChaine c) {
        cstChaine.add(c);
    }

    public void ajouter(String s, Symbole symbole) {
        if (variables.containsKey(s))
            throw new AnalyseSemantiqueException("Variable " + s + " déjà déclarée");
        variables.put(s, symbole);
    }

    public String toMIPSSegmentData() { // appelez cette fonctions pendant la génération du segment .data dans Programme.toMIPS()
        StringBuilder sb = new StringBuilder();
        for (ConstanteChaine c : cstChaine)
            sb.append(c.toMIPSSegmentData());
        return sb.toString();
    }
}

