package zoot.arbre;


import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;
import zoot.tds.symboles.Signature;

public class Fonction extends ArbreAbstrait {
    protected BlocDInstructions instructions;
    private final int nbParams;
    private final String id;
    private int nbBloc = 0;

    public Fonction(String idf, int nbParams, BlocDInstructions li, int n) {
        super(n);
        instructions = li;
        id = idf;
        this.nbParams = nbParams;
    }

    @Override
    public void verifier() {
        if (instructions.getReturnInstructionLine() < 0) {
            throw new AnalyseSemantiqueException("La fonction " + id + " n'a pas d'instruction retour", noLigne);
        }

        Signature fonction = TableDeSymboles.getInstance().identifierFonction(id, nbParams, getNoLigne());
        this.nbBloc = fonction.getNbBlock();
        int typeFonction = fonction.getTypeSymbole();
        if (instructions.getReturnInstructionType() != typeFonction) {
            throw new AnalyseSemantiqueException("Le type de retour declaré (" + fonction.getType().toString() + ") de la fonction " + id + " est différent du type retourné", getNoLigne());
        }
        instructions.verifier();
    }

    @Override
    public String toMIPS() {
        StringBuilder mips = new StringBuilder();
        mips.append(String.format("%s_%d:\n", id, nbParams));
        mips.append("\t# Prologue\n");
        mips.append("\t# Save return address\n");
        mips.append("\tsw $ra, 0($sp)\n");
        mips.append("\taddi $sp, $sp, -4");
        mips.append("\t# Save dynamic linking\n");
        mips.append("\tsw $s7, 0($sp)\n");
        mips.append("\taddi $sp, $sp, -4");
        mips.append("\t# Move $s7 to its new position\n");
        mips.append("\tmove $s7, $sp\n");
        mips.append(String.format("addi $sp, $sp, %d\n", -TableDeSymboles.getInstance().getTailleZoneVariablesBloc(nbBloc)));

        mips.append(instructions.toMIPS());

        mips.append("\t# Epilogue\n");
        mips.append("\t# Depiler les variables locales\n");
        mips.append(String.format("addi $sp, $sp, %d\n", TableDeSymboles.getInstance().getTailleZoneVariablesBloc(nbBloc)));
        mips.append("\t# Depiler $s7\n");
        mips.append("\taddi $sp, $sp, 4\n");
        mips.append("\tlw $s7, 0($sp)\n");
        mips.append("\t# Depiler $ra\n");
        mips.append("\taddi $sp, $sp, 4\n");
        mips.append("\tlw $ra, 0($sp)\n");
        mips.append("\tjr $ra\n");

        return mips.toString();
    }
}
