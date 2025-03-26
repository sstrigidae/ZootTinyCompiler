package zoot.arbre.expressions;

public abstract class Constante extends Expression {
    protected String cste;

    protected Constante(String texte, int n) {
        super(n);
        cste = texte;
    }

    @Override
    public void verifier() {
    }

    @Override
    public String toString() {
        return cste;
    }

    public abstract int getCodeAffichageMips();

    @Override
    public String outputMips(){
        return String.format("""
                            # Afficher une constante
                            move $a0, $v0
                            li $v0, %d
                            syscall
                    """, getCodeAffichageMips());
    }

    @Override
    public int getNombreDePlaces() {
        return 0;
    }
}
