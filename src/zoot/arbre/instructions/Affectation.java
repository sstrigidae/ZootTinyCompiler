package zoot.arbre.instructions;

import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;
import zoot.tds.symboles.Symbole;

public class Affectation extends Instruction{
    protected Expression exp;
    private final String id;

    public Affectation(String idf, Expression e, int n) {
        super(n);
        id = idf;
        exp = e;
    }

    @Override
    public void verifier() {
        Symbole symbole = TableDeSymboles.getInstance().identifier(id, getNoLigne());
        if (symbole.getTypeSymbole() != exp.getType()) {
            System.out.println(symbole.getTypeSymbole());
            System.out.println(exp.getType());
            throw new AnalyseSemantiqueException("Type de l'expression ne corresponde pas à type de la variable " + id, getNoLigne());
        }
    }

    @Override
    public String toMIPS() {
        return "\t# Affectation " + id + " = " + exp.toString() + "\n" +
                exp.toMIPS() +
                "\t#Sauvegerde de la valeur dans la variable\n" +
                String.format("\tsw $v0, -%d($s7)\n", TableDeSymboles.getInstance().getDecalage(id, getNoLigne()));
    }

    @Override
    public String getTypeInstruction() {
        return "Affectation";
    }
}
