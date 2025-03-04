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

        TableDeSymboles tds = TableDeSymboles.getInstance();
        if (tds.getFreeReturn() != 0) {
            throw new AnalyseSemantiqueException("Il existe un retour libre", tds.getFreeReturn());
        }
    }

    @Override
    public void verifier() {
        instructions.verifier();
        fonctions.verifier();
    }

    @Override
    public String toMIPS() {
        StringBuilder sb = new StringBuilder();
        sb.append(".data\n");
        sb.append("div_by_zero_msg: .asciiz \"Erreur: Division par zéro\"\n");
        sb.append("inf_loop:        .asciiz \"Erreur sémantique : condition toujours vraie, boucle infinie\"\n");
        sb.append("booleenVrai : .asciiz \"vrai\"\n");
        sb.append("booleenFaux : .asciiz \"faux\"\n");

        sb.append(TableDeSymboles.getInstance().toMIPSSegmentData());

        sb.append(".text\n");
        sb.append("main : \n");
        if (TableDeSymboles.getInstance().getTailleZoneVariables() != 0) {
            sb.append("""
                        # Initialiser s7 avec sp (initialisation de la base des variables)
                        move $s7,$sp \n
                """);
            sb.append("\t# reservation de l'espace pour ")
                    .append(TableDeSymboles.getInstance().getTailleZoneVariables()/4)
                    .append(" variables \n");
            sb.append("\taddi $sp, $sp, -").append(TableDeSymboles.getInstance().getTailleZoneVariables()).append("\n \n");
        }
        sb.append(instructions.toMIPS());
        sb.append("""
                    li $v0, 10
                    syscall
                    # Fin d'algo
            division_by_zero_error:
                    li $v0, 4
                    la $a0, div_by_zero_msg \s
                    syscall
                    li $v0, 10
                    syscall
            """);
        sb.append(fonctions.toMIPS());
        return sb.toString();
    }
}
