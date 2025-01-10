package zoot.arbre;

import zoot.arbre.BlocDInstructions;
import zoot.tds.TableDeSymboles;

public class Programme extends ArbreAbstrait {
    protected BlocDInstructions instructions;

    public Programme(BlocDInstructions li) {
        super(-1);
        instructions = li;
    }

    @Override
    public void verifier() {
        throw new UnsupportedOperationException("fonction verifier non définie");
    }

    @Override
    public String toMIPS() {
        throw new UnsupportedOperationException("fonction toMips non définie");
    }
}
