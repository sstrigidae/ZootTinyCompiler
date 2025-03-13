package zoot.arbre;

import zoot.arbre.instructions.Condition;
import zoot.arbre.instructions.Instruction;
import zoot.arbre.instructions.Loop;
import zoot.arbre.instructions.Retourner;

import java.util.ArrayList;

public class BlocDInstructions extends ArbreAbstrait {
    protected ArrayList<Instruction> instructions = new ArrayList<>();

    public BlocDInstructions(int n) {
        super(n);
    }

    public void ajouter(Instruction i) {
        instructions.add(i);
    }

    public int getReturnInstructionLine() {
        for (int i = instructions.size()-1; i >= 0; i--) {
            if (instructions.get(i).getTypeInstruction().equals("loop")) {
                Loop loop = (Loop) instructions.get(i);
                if (loop.getReturnInstructionLine() > -1) {
                    return loop.getReturnInstructionLine();
                }
            }

            if (instructions.get(i).getTypeInstruction().equals("condition")) {
                Condition condition = (Condition) instructions.get(i);
                if (condition.getReturnInstructionLine() > -1) {
                    return condition.getReturnInstructionLine();
                }
            }

            if (instructions.get(i).getTypeInstruction().equals("retourner")) {
                return instructions.get(i).getNoLigne();
            }
        }
        return -1;
    }

    public int getReturnInstructionType() {
        for (int i = instructions.size()-1; i >= 0; i--) {
            if (instructions.get(i).getTypeInstruction().equals("loop")) {
                Loop loop = (Loop) instructions.get(i);
                if (loop.getReturnInstructionType() > -1) {
                    return loop.getReturnInstructionType();
                }
            }

            if (instructions.get(i).getTypeInstruction().equals("condition")) {
                Condition condition = (Condition) instructions.get(i);
                if (condition.getReturnInstructionType() > -1) {
                    return condition.getReturnInstructionType();
                }
            }

            if (instructions.get(i).getTypeInstruction().equals("retourner")) {
                return ((Retourner)instructions.get(i)).getTypeExpression();
            }
        }
        return -1;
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
