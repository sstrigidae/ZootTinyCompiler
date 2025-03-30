import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import zoot.arbre.expressions.ConstanteEntiere;
import zoot.arbre.expressions.Variable;
import zoot.arbre.expressions.arithmetics.Minus;
import zoot.arbre.expressions.arithmetics.Multiply;
import zoot.arbre.expressions.arithmetics.Plus;

public class TestErshov {
    @Test
    void testErshov() {
        Variable a = new Variable("a", 0, 0);
        Variable b = new Variable("b", 0, 0);
        Variable e = new Variable("e", 0, 0);
        Variable z = new Variable("z", 0, 0);
        Variable u = new Variable("u", 0, 0);

        ConstanteEntiere one = new ConstanteEntiere("1", 1);
        Plus plus1 = new Plus(e, one, 0);
        Minus minus1 = new Minus(a, plus1, 0);
        Multiply multiply = new Multiply(minus1, b, 0);
        Plus plus2 = new Plus(a, multiply, 0);
        Plus plus3 = new Plus(z, u, 0);
        Minus minus2 = new Minus(plus3, plus2, 0);

        Assertions.assertEquals(3, minus2.getNombreDePlaces());
    }
}
