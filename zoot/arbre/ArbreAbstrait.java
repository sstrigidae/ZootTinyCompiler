package zoot.arbre;

public abstract class ArbreAbstrait {
    protected int noLigne; // numéro de ligne du début de l'instruction

    protected ArbreAbstrait(int n) {
        noLigne = n;
    }

    public int getNoLigne() {
        return noLigne;
    }

    public abstract void verifier();
    public abstract String toMIPS();
}
