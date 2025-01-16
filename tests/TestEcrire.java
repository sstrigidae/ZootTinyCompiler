import org.junit.jupiter.api.Test;
import zoot.arbre.expressions.ConstanteEntiere;
import zoot.arbre.instructions.Ecrire;

public class TestEcrire {
    @Test
    void testEcrireEntiere() {
        Ecrire ecrireEnt = new Ecrire(new ConstanteEntiere("4", 0), 0);
        System.out.println(ecrireEnt.toMIPS());
    }
}