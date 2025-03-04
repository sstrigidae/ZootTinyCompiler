package zoot.arbre;

import java.util.ArrayList;

public class BlocFonctions extends ArbreAbstrait {
    protected ArrayList<Fonction> fonctions = new ArrayList<>();

    public BlocFonctions(int n) {
        super(n);
    }

    public void ajouter(Fonction i) {
        fonctions.add(i);
    }

    @Override
    public void verifier() {
        for (Fonction i : fonctions) {
            i.verifier();
        }
    }

    @Override
    public String toMIPS() {
        StringBuilder sb = new StringBuilder();
        sb.append("fonctions:\n");
        for (Fonction i : fonctions) {
            sb.append(i.toMIPS()).append("\n");
        }
        return sb.toString();
    }

    public boolean isEmpty() {
        return fonctions == null || fonctions.isEmpty();
    }
}
