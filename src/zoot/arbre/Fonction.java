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
        int localVarSize = TableDeSymboles.getInstance().getTailleZoneVariables();
        int numParams = params.size();
        int frameSize = localVarSize + 8;
        if (frameSize < 32) {
            frameSize = 32;
        }

        StringBuilder mips = new StringBuilder();
        mips.append(String.format("%s_%d:\n", id, numParams));
        mips.append("\t# Prologue\n");
        mips.append(String.format("\taddi $sp, $sp, -%d\n", frameSize));
        mips.append(String.format("\tsw $ra, %d($sp)\n", frameSize - 4));
        mips.append(String.format("\tsw $s7, %d($sp)\n", frameSize - 8));
        mips.append("\tmove $s7, $sp\n");

        if (numParams > 0) {
            mips.append(String.format("\t# Parameters are expected at offsets %d, %d, ... relative to $s7\n", frameSize, frameSize + 4));
        }

        mips.append(instructions.toMIPS());

        mips.append("\t# Epilogue\n");
        mips.append("\tmove $sp, $s7\n");
        mips.append(String.format("\tlw $s7, %d($sp)\n", frameSize - 8));
        mips.append(String.format("\tlw $ra, %d($sp)\n", frameSize - 4));
        mips.append(String.format("\taddi $sp, $sp, %d\n", frameSize));
        mips.append("\tjr $ra\n");

        return mips.toString();
    }
}
