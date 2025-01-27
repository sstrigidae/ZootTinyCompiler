package zoot.arbre;

import zoot.arbre.instructions.Instruction;
import java.util.ArrayList;

public class BlocDInstructions extends ArbreAbstrait {
    protected ArrayList<Instruction> instructions = new ArrayList<>();

    public BlocDInstructions(int n) {
        super(n);
    }

    public void ajouter(Instruction i) {
        instructions.add(i);
    }

    @Override
    public void verifier() {
        throw new UnsupportedOperationException("fonction verifier non définie");
    }

    @Override
    public String toMIPS() {
        StringBuilder sb = new StringBuilder();
        for (Instruction i : instructions) {
            System.out.println(i.getNoLigne());
            sb.append(i.toMIPS()).append("\n");
        }
        return sb.toString();
    }
}
