package zoot.arbre.instructions;

import zoot.analyse.CodesLexicaux;
import zoot.arbre.BlocDInstructions;
import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;

public class Condition extends Instruction {

    private Expression expression;
    private BlocDInstructions cond;
    private boolean bool;

    public Condition(Expression exp, BlocDInstructions instructions,  int n) {
        super(n);
        this.bool = false;
        this.expression = exp;
        this.cond = instructions;
    }

    @Override
    public void verifier() {
        expression.verifier();
        cond.verifier();
        if (expression.getType() != CodesLexicaux.BOOLEEN) {
            throw new AnalyseSemantiqueException("L'expression conditionnelle n'est pas booléenne", getNoLigne());
        }
    }

    @Override
    public String toMIPS() {
        String labelEnd = "endif_" + this.hashCode(); // Unique label for endif
        return expression.toMIPS() + """  
                \t\tbeq $v0, $zero, """ + labelEnd + "\n" +
                cond.toMIPS() + """  
        """ + labelEnd + ":\n";
    }

}
