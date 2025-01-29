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
        Symbole symbole = TableDeSymboles.getInstance().identifier(id, getNoLigne());
        decalage = TableDeSymboles.getInstance().getDecalage(id, getNoLigne());
        if (symbole.getTypeSymbole() != exp.getType()) throw new AnalyseSemantiqueException("Type de l'expression ne corresponde pas à type de la variable " + id, getNoLigne());
    }

    @Override
    public String toMIPS() {
        throw new UnsupportedOperationException("fonction toMIPS non définie");
    }
}
