import org.junit.jupiter.api.Test;
import zoot.arbre.ArbreAbstrait;
import zoot.arbre.BlocDInstructions;
import zoot.arbre.BlocFonctions;
import zoot.arbre.Programme;

public class TestProgramme {
    @Test
    void testDebFin() {
        ArbreAbstrait arbreAbstrait = new Programme(new BlocFonctions(0), new BlocDInstructions(0));
        System.out.println(arbreAbstrait.toMIPS());
    }
}
