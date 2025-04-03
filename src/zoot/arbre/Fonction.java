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
        int localVarsSize = TableDeSymboles.getInstance().getTailleZoneVariables();
        return  id + "_" + params.size() + ":\n" +
                "\t# Prologue\n" +
                "\taddi $sp, $sp, -" + (localVarsSize + 8) + "\n" +
                "\tsw $ra, " + localVarsSize + "($sp)\n" +
                "\tsw $s7, " + (localVarsSize - 4) + "($sp)\n" +
                "\tmove $s7, $sp\n" +
                instructions.toMIPS() + "\n" +
                "\t# Epilogue\n" +
                "\tmove $sp, $s7\n" +
                "\tlw $s7, " + (localVarsSize - 4) + "($sp)\n" +
                "\tlw $ra, " + localVarsSize + "($sp)\n" +
                "\taddi $sp, $sp, " + (localVarsSize + 8) + "\n" +
                "\tjr $ra\n";
    }
}
