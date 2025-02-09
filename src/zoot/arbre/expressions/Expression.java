package zoot.arbre.expressions;

import zoot.arbre.ArbreAbstrait;

public abstract class Expression extends ArbreAbstrait {
    protected Type type;
    protected Expression(int n) {
        super(n);
        this.type = Type.ARITHMETIC;
    }

    public abstract String outputMips();

    public abstract int getType();
}
