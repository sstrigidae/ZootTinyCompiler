package zoot.arbre;

import zoot.tds.TableDeSymboles;

public class Programme extends ArbreAbstrait {
    protected BlocDInstructions instructions;

    public Programme(BlocDInstructions li) {
        super(-1);
        instructions = li;
    }

    @Override
    public void verifier() {
        instructions.verifier();
    }

    @Override
    public String toMIPS() {
        StringBuilder sb = new StringBuilder();
        TableDeSymboles tds = TableDeSymboles.getInstance();
        if (!tds.toMIPSSegmentData().isEmpty() || tds.existeBooleen()) {
            sb.append(".data\n");
        }
        if (tds.existeBooleen()) {
            sb.append("booleenVrai : .asciiz \"vrai\"\n");
            sb.append("booleenFaux : .asciiz \"faux\"\n");
        }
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
        return sb.toString();
    }
}
