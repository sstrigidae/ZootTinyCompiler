package zoot.arbre;

import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;

public class Fonction extends ArbreAbstrait {
    protected BlocDInstructions instructions;
    private final String id;

    public Fonction(String idf, BlocDInstructions li, int n) {
        super(n);
        instructions = li;
        id = idf;

        // if hasReturn() is false at the moment of creation of a function, an error is triggered
//        if (!TableDeSymboles.getInstance().hasReturn()) {
//            throw new AnalyseSemantiqueException("La fonction " + idf + " n'a pas d'instruction retour", n);
//        }
    }

    @Override
    public void verifier() {
        instructions.verifier();
    }

    @Override
    public String toMIPS() {
        return instructions.toMIPS();
    }
}
