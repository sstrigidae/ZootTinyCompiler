package zoot.arbre.instructions;

import zoot.arbre.*;
import zoot.arbre.expressions.Expression;

public class Loop extends Instruction {
    private BlocDInstructions instructions;
    private Expression condition;

    public Loop(BlocDInstructions instructions, Expression condition, int ligne) {
        super(ligne);
        this.instructions = instructions;
        this.condition = condition;
    }

    @Override
    public void verifier() {
        instructions.verifier();
        condition.verifier();
    }

    @Override
    public String toMIPS() {
        String labelLoopStart = "loop_start_" + this.hashCode();
        String labelLoopEnd = "loop_end_" + this.hashCode();
        StringBuilder mips = new StringBuilder();
        mips.append(labelLoopStart).append(":\n");
        mips.append(instructions.toMIPS());
        mips.append(condition.toMIPS());
        mips.append("bgtz $v0, ").append(labelLoopEnd).append("\n");
        mips.append("j ").append(labelLoopStart).append("\n");
        mips.append(labelLoopEnd).append(":\n");
        return mips.toString();
    }
}
