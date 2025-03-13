package zoot.arbre;

import zoot.arbre.instructions.Condition;
import zoot.arbre.instructions.Instruction;
import zoot.arbre.instructions.Loop;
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
                int returnLineIf = condition.getReturnInstructionLineIf();
                int returnLineElse = condition.getReturnInstructionLineElse();
                if (returnLineElse > -1 && returnLineIf > -1) {
                    return condition.noLigne;
                }
            }

            if (instructions.get(i).getTypeInstruction().equals("retourner")) {
                return instructions.get(i).getNoLigne();
            }
        }
        return -1;
    }

    public int getReturnInstructionType() {
        ArrayList<Integer> retours = new ArrayList<>();
        for (Instruction instruction : instructions) {
            if (instruction.getTypeInstruction().equals("loop")) {
                Loop loop = (Loop) instruction;
                if (loop.getReturnInstructionType() > -1) {
                    retours.add(loop.getReturnInstructionType());
                }
            }

            if (instruction.getTypeInstruction().equals("condition")) {
                Condition condition = (Condition) instruction;
                int returnTypeIf = condition.getReturnInstructionTypeIf();
                int returnTypeElse = condition.getReturnInstructionTypeElse();

                if (returnTypeElse != -2 && returnTypeIf != returnTypeElse) {
                    throw new AnalyseSemantiqueException("Le type de retour est different dans si et sinon", noLigne);
                } else {
                    retours.add(returnTypeIf);
                }
            }

            if (instruction.getTypeInstruction().equals("retourner")) {
                retours.add(((Retourner)instruction).getTypeExpression());
            }
        }

        if (retours.isEmpty()) {
            return -1;
        }

        for (int type : retours) {
            if (type != retours.getFirst()) {
                return -1;
            }
        }
        return retours.getFirst();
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
