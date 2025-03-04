package zoot.arbre;


import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;
import zoot.tds.symboles.Symbole;

public class Fonction extends ArbreAbstrait {
    protected BlocDInstructions instructions;
    private final String id;

    public Fonction(String idf, BlocDInstructions li, int n) {
        super(n);
        instructions = li;
        id = idf;

        TableDeSymboles tds = TableDeSymboles.getInstance();
        if (tds.getFreeReturn() == 0) {
            throw new AnalyseSemantiqueException("La fonction " + idf + " n'a pas d'instruction retour", n);
        }
        // Comparison of declared and returned types
        Symbole fonction = tds.identifierFonction(idf, n);
        int typeRetourne = tds.getTypeFreeReturn();
        int typeFonction = fonction.getTypeSymbole();
        if (typeRetourne != typeFonction) {
            throw new AnalyseSemantiqueException("Le type de retour declaré (" + fonction.getType().toString() + ") de la fonction " + idf + " est différent de type retourné", tds.getFreeReturn());
        }
    }

    @Override
    public void verifier() {
        instructions.verifier();
    }

    @Override
    public String toMIPS() {
        return  id+":\n"+
                instructions.toMIPS();
    }
}
