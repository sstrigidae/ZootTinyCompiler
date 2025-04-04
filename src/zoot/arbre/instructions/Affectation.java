package zoot.arbre.instructions;

import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;
import zoot.tds.symboles.Symbole;

public class Affectation extends Instruction{
    protected Expression exp;
    private final String id;
    private final int nbBloc;

    public Affectation(String idf, int nbBloc, Expression e, int n) {
        super(n);
        id = idf;
        exp = e;
        this.nbBloc = nbBloc;
    }

    @Override
    public void verifier() {
        exp.verifier();
        Symbole symbole = TableDeSymboles.getInstance().identifier(id, nbBloc, getNoLigne());
        if (symbole.getTypeSymbole() != exp.getType()) {
            throw new AnalyseSemantiqueException("Type de l'expression ne corresponde pas à type de la variable " + id, getNoLigne());
        }
    }

    @Override
    public String toMIPS() {
        int offset = TableDeSymboles.getInstance().getDecalage(id, nbBloc, getNoLigne());
        if (TableDeSymboles.getInstance().identifier(id, nbBloc, getNoLigne()).isLocal()) {
            return "\t# Affectation " + id + " = " + exp.toString() + "\n" +
                    exp.toMIPS() +
                    "\t# Store value in local variable\n" +
                    String.format("\tsw $v0, -%d($s7)\n", offset);
        }
        else {
            return "\t# Affectation " + id + " = " + exp.toString() + "\n" +
                    exp.toMIPS() +
                    "\t# Store value in local variable\n" +
                    String.format("\tsw $v0, -%d($s3)\n", offset);
        }
    }

    @Override
    public String getTypeInstruction() {
        return "affectation";
    }
}
