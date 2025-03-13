package zoot.arbre.instructions;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.BlocDInstructions;
import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;

public class Condition extends Instruction {

    private Expression expression;
    private BlocDInstructions ifInst;
    private BlocDInstructions elseInst;

    public Condition(Expression exp, BlocDInstructions ifInstructions,  int n) {
        super(n);
        this.expression = exp;
        this.ifInst = ifInstructions;
    }

    public Condition(Expression exp, BlocDInstructions ifInstructions, BlocDInstructions elseInstructions,  int n) {
        super(n);
        this.expression = exp;
        this.ifInst = ifInstructions;
        this.elseInst = elseInstructions;
    }

    @Override
    public void verifier() {
        expression.verifier();
        ifInst.verifier();
        if (elseInst != null) {
            if (elseInst.isEmpty()) {
                throw new AnalyseSemantiqueException("Erreur sémantique : Le bloc 'else' est vide.", getNoLigne());
            }
            elseInst.verifier();
        }

        if (expression.getType() != CodesLexicaux.BOOLEEN) {
            throw new AnalyseSemantiqueException("L'expression conditionnelle n'est pas booléenne", getNoLigne());
        }
    }


    @Override
    public String toMIPS() {
        String labelElse = (elseInst != null) ? "else_" + this.hashCode() : null;
        String labelEnd = "endif_" + this.hashCode();
        StringBuilder mips = new StringBuilder();
        mips.append(expression.toMIPS());
        mips.append("beq $v0, $zero, ");
        if (elseInst != null) {
            mips.append(labelElse).append("\n");
        } else {
            mips.append(labelEnd).append("\n");
        }
        mips.append(ifInst.toMIPS());
        if (elseInst != null) {
            mips.append("j ").append(labelEnd).append("\n");
            mips.append(labelElse).append(":\n");
            mips.append(elseInst.toMIPS());
        }
        mips.append(labelEnd).append(":\n");
        return mips.toString();
    }

    @Override
    public String getTypeInstruction() {
        return "condition";
    }

    public int getReturnInstructionLineIf() {
        return ifInst.getReturnInstructionLine();
    }

    public int getReturnInstructionLineElse() {
        return elseInst != null ? elseInst.getReturnInstructionLine() : -2; // -2 means else block is empty
    }

    public int getReturnInstructionTypeIf() {
        return ifInst.getReturnInstructionType();
    }

    public int getReturnInstructionTypeElse() {
        return elseInst != null ? elseInst.getReturnInstructionType() : -2; // -2 means else block is empty
    }
}
