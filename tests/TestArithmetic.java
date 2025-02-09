import zoot.arbre.expressions.ConstanteEntiere;
import zoot.arbre.expressions.Expression;
import zoot.arbre.expressions.Type;
import zoot.arbre.expressions.arithmetics.Divide;
import zoot.arbre.expressions.arithmetics.Minus;
import zoot.arbre.expressions.arithmetics.Multiply;
import zoot.arbre.expressions.arithmetics.Plus;


public class TestArithmetic {
    public static void main(String[] args) {
        Expression e1 = new ConstanteEntiere("5", 1);
        Expression e2 = new ConstanteEntiere("3", 1);
        Expression sum = new Plus(e1, e2, 1);
        Expression diff = new Minus(e1, e2, 1);
        Expression prod = new Multiply(e1, e2, 1);
        Expression div = new Divide(e1, e2,  1);

        System.out.println("Addition:\n" + sum.toMIPS());
        System.out.println("Subtraction:\n" + diff.toMIPS());
        System.out.println("Multiplication:\n" + prod.toMIPS());
        System.out.println("Division:\n" + div.toMIPS());
    }
}
