package zoot.arbre.instructions;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.*;
import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;

public class Loop extends Instruction {
    private final BlocDInstructions instructions;
    private final Expression condition;

    public Loop(BlocDInstructions instructions, Expression condition, int ligne) {
        super(ligne);
        this.instructions = instructions;
        this.condition = condition;
    }

    @Override
    public void verifier() {
        instructions.verifier();
        condition.verifier();
        if (this.condition.getType() != CodesLexicaux.BOOLEEN) {
            throw new AnalyseSemantiqueException("Erreur de type: L'expression conditionnelle n'est pas booléenne", getNoLigne());
        }
    }

    @Override
    public String toMIPS() {
        String labelLoopStart = "loop_start_" + this.hashCode();
        String labelLoopEnd = "loop_end_" + this.hashCode();
        StringBuilder mips = new StringBuilder();
        if (condition != null && condition.toString().equals("vrai")) {
            mips.append("\t# WARNING: Infinite loop detected (condition is always true - jusqu'à vrai)\n");
            mips.append("\tli $v0, 4\n");
            mips.append("\tla $a0, inf_loop\n");
            mips.append("\tsyscall\n");
            mips.append("\tli $v0, 10\n");
            mips.append("\tsyscall\n");
            return mips.toString();
        }
        mips.append(labelLoopStart).append(":\n");
        mips.append(instructions.toMIPS());
        mips.append(condition.toMIPS());
        mips.append("\tbgtz $v0, ").append(labelLoopEnd).append("\n");
        mips.append("j ").append(labelLoopStart).append("\n");
        mips.append(labelLoopEnd).append(":\n");
        return mips.toString();
    }

    @Override
    public String getTypeInstruction() {
        return "loop";
    }

    public int getReturnInstructionLine() {
        return instructions.getReturnInstructionLine();
    }

    public int getReturnInstructionType() {
        return instructions.getReturnInstructionType();
    }
}
