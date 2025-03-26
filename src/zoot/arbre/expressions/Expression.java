package zoot.arbre.expressions;

import zoot.arbre.ArbreAbstrait;

public abstract class Expression extends ArbreAbstrait {
    protected Expression(int n) {
        super(n);
    }

    public abstract String outputMips();

    public abstract int getType();

    public abstract int getNombreDePlaces();
}
