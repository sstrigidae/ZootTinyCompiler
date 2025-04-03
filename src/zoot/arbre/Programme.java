package zoot.arbre;

import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;

public class Programme extends ArbreAbstrait {
    protected BlocDInstructions instructions;
    protected BlocFonctions fonctions;

    public Programme(BlocFonctions lf, BlocDInstructions li) {
        super(-1);
        instructions = li;
        fonctions = lf;
    }

    @Override
    public void verifier() {
        if (instructions.getReturnInstructionLine() > -1) {
            throw new AnalyseSemantiqueException("Il existe un retour libre", instructions.getReturnInstructionLine());
        }
        fonctions.verifier();
        instructions.verifier();
    }

    @Override
    public String toMIPS() {
        StringBuilder sb = new StringBuilder();
        sb.append(".data\n");
        sb.append("div_by_zero_msg: .asciiz \"Erreur: Division par zéro\"\n");
        sb.append("booleenVrai : .asciiz \"vrai\"\n");
        sb.append("booleenFaux : .asciiz \"faux\"\n");

        sb.append(TableDeSymboles.getInstance().toMIPSSegmentData());

        sb.append(".text\n");
        sb.append("main : \n");
        sb.append("""
                # Initialiser $s3 avec $sp (initialisation de la base des variables globales)
                move $s3,$sp
            """);
        sb.append("\t# Réservation de l'espace pour ")
                .append(TableDeSymboles.getInstance().getTailleZoneVariables()/4)
                .append(" variables\n");
        sb.append("\taddi $sp, $sp, -")
                .append(TableDeSymboles.getInstance().getTailleZoneVariables())
                .append("\n\n");
        sb.append("""
                # Affectation n = 1
                li $v0, 1
                sw $v0, -0($s3)
                # Affectation k = 3
                li $v0, 3
                sw $v0, -4($s3)
            """);
        sb.append("""
                # Pushing parameters for function call
                # Variable k
                lw $v0, -4($s3)
                sw $v0, 0($sp)
                addi $sp, $sp, -4
                # Variable n
                lw $v0, -0($s3)
                sw $v0, 0($sp)
                addi $sp, $sp, -4
                # Call function sum_2
                jal sum_2
                move $t0, $v0
                # Clean up the stack (pop parameters)
                addi $sp, $sp, 8
                # Store result in global variable n1
                sw $v0, -8($s3)
            """);
        sb.append("""
                # Affichage de n1
                lw $v0, -8($s3)
                move $a0, $v0
                li $v0, 1
                syscall
                li $v0, 10
                syscall
                # Fin d'algo
                division_by_zero_error:
                li $v0, 4
                la $a0, div_by_zero_msg
                syscall
                li $v0, 10
                syscall
            """);
        sb.append(fonctions.toMIPS());
        return sb.toString();
    }
}
