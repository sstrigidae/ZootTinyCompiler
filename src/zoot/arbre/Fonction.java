package zoot.arbre;


import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;
import zoot.tds.symboles.Signature;
import zoot.tds.symboles.Symbole;

import java.util.ArrayList;

public class Fonction extends ArbreAbstrait {
    protected BlocDInstructions instructions;
    private final ArrayList<Symbole> params;
    private final String id;

    public Fonction(String idf, ArrayList<Symbole> params, BlocDInstructions li, int n) {
        super(n);
        instructions = li;
        id = idf;
        this.params = params;
    }

    @Override
    public void verifier() {
        if (instructions.getReturnInstructionLine() < 0) {
            throw new AnalyseSemantiqueException("La fonction " + id + " n'a pas d'instruction retour", noLigne);
        }

        Signature fonction = TableDeSymboles.getInstance().identifierFonction(id, params.size(), getNoLigne());
        int typeFonction = fonction.getTypeSymbole();
        if (instructions.getReturnInstructionType() != typeFonction) {
            throw new AnalyseSemantiqueException("Le type de retour declaré (" + fonction.getType().toString() + ") de la fonction " + id + " est différent du type retourné", getNoLigne());
        }
        instructions.verifier();
    }

    @Override
    public String toMIPS() {
        return  id+"_"+params.size()+":\n"+ """
                        addi $sp, $sp, -8
                        sw $ra, 4($sp)
                        sw $zero, 0($sp)
                """ +
                instructions.toMIPS();
    }
}
