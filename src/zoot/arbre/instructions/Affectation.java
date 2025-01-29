package zoot.arbre.instructions;

import zoot.arbre.expressions.Expression;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;
import zoot.tds.symboles.Symbole;

public class Affectation extends Instruction{
    protected Expression exp;
    private final String id;
    private int decalage;

    public Affectation(String idf, Expression e, int n) {
        super(n);
        id = idf;
        exp = e;
    }

    @Override
    public void verifier() {
        Symbole symbole = TableDeSymboles.getInstance().identifier(id);
        decalage = TableDeSymboles.getInstance().getDecalage(id);
        if (symbole.getTypeSymbole() != exp.getType()) throw new AnalyseSemantiqueException("La valeur d'expression ne corresponde pas à la valeud de la variable " + id);
    }

    @Override
    public String toMIPS() {
        throw new UnsupportedOperationException("fonction toMIPS non définie");
    }
}
