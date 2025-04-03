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
        // Compute frame size: space for local variables + 8 bytes for saved $ra and $s7.
        // Also, we need space for parameters to be copied. Our working sum_2 uses a minimum frame size of 32 bytes.
        int frameSize = localVarSize + 8;
        if (frameSize < 32) {
            frameSize = 32;
        }

        StringBuilder mips = new StringBuilder();
        // Function label: e.g. "sum_2:" or "functionName_paramCount:"
        mips.append(String.format("%s_%d:\n", id, numParams));
        mips.append("\t# Prologue\n");
        // Reserve the frame (frameSize bytes)
        mips.append(String.format("\taddi $sp, $sp, -%d\n", frameSize));
        // Save $ra and $s7 at fixed offsets in the frame
        mips.append(String.format("\tsw $ra, %d($sp)\n", frameSize - 4));
        mips.append(String.format("\tsw $s7, %d($sp)\n", frameSize - 8));
        mips.append("\tmove $s7, $sp\n");

        // Copy parameters from caller's area into local slots.
        // Caller is expected to push parameters just before the call so that:
        //    parameter 0 is at offset frameSize (e.g. 32) from $s7,
        //    parameter 1 at offset frameSize+4 (e.g. 36), etc.
        for (int i = 0; i < numParams; i++) {
            int callerOffset = frameSize + i * 4;
            int localSlot = i * 4; // We'll store parameter i at offset -localSlot($s7)
            mips.append(String.format("\tlw $t0, %d($s7)\n", callerOffset));
            mips.append(String.format("\tsw $t0, -%d($s7)\n", localSlot));
        }

        // Insert code for the function body (instructions)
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
