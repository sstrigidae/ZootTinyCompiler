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
        int decalage = -1;
        try {
            decalage = TableDeSymboles.getInstance().getDecalage(id, nbBloc, getNoLigne());
        } catch (AnalyseSemantiqueException e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        return "\t# Affectation " + id + " = " + exp.toString() + "\n" +
                exp.toMIPS() +
                "\t#Sauvegerde de la valeur dans la variable\n" +
                String.format("\tsw $v0, -%d($s7)\n", decalage);
    }

    @Override
    public String getTypeInstruction() {
        return "affectation";
    }
}
