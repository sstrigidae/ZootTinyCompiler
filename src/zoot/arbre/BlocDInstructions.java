package zoot.arbre;

import zoot.arbre.instructions.Instruction;
import zoot.arbre.instructions.Retourner;
import zoot.exceptions.AnalyseSemantiqueException;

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
        for (Instruction i : instructions) {
            i.verifier();
        }
    }

    @Override
    public String toMIPS() {
        StringBuilder sb = new StringBuilder();
        for (Instruction i : instructions) {
            sb.append(i.toMIPS()).append("\n");
        }
        return sb.toString();
    }

    public boolean isEmpty() {
        return instructions == null || instructions.isEmpty();
    }
}
