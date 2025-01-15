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
        throw new UnsupportedOperationException("fonction verifier non définie");
    }

    @Override
    public String toMIPS() {
        StringBuilder sb = new StringBuilder();
        if (!TableDeSymboles.getInstance().toMIPSSegmentData().isEmpty()) {
            sb.append(".data\n");
            sb.append(TableDeSymboles.getInstance().toMIPSSegmentData());
        }
        sb.append(".text\n");
        sb.append("main : \n");
        sb.append("""
                    # initialiser s7 avec sp (initialisation de la base des variables)
                    move $s7,$sp
                """);
        //TODO uncomment after finishing instructions.toMIPS()
        //sb.append(instructions.toMIPS());
        sb.append("""
                end :
                    li $v0, 0
                    syscall""");
        return sb.toString();
    }
}
