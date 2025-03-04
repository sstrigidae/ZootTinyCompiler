package zoot.tds;

import zoot.arbre.expressions.ConstanteChaine;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.symboles.Symbole;

import java.util.ArrayList;
import java.util.HashMap;

public class TableDeSymboles {
    static final TableDeSymboles instance = new TableDeSymboles(); // singleton pattern
    protected ArrayList<ConstanteChaine> cstChaine = new ArrayList<>();
    protected HashMap<String, Symbole> variables = new HashMap<>();
    protected HashMap<String, Symbole> fonctions = new HashMap<>();
    private int tailleZoneVariables = 0;
    private int freeReturn = 0;  // a variable to know if somewhere exist a free return (int for nbLigne)
    private int typeFreeReturn = 0;

    private TableDeSymboles() {}

    public static TableDeSymboles getInstance() {
        return instance;
    }

    public void ajouter(ConstanteChaine c) {
        cstChaine.add(c);
    }

    public void ajouter(String s, Symbole symbole, int nbLigne) throws AnalyseSemantiqueException {
        if (variables.containsKey(s))
            throw new AnalyseSemantiqueException("Double déclaration de la variable " + s, nbLigne);
        variables.put(s, symbole);
        tailleZoneVariables += symbole.getTaille();
    }

    public Symbole identifier(String id, int nbLigne) throws AnalyseSemantiqueException {
        if (variables.containsKey(id)) {
            return variables.get(id);
        }
        throw new AnalyseSemantiqueException("La variable " + id + " n'a pas été declaré", nbLigne);
    }

    public void ajouterFonction(String s, Symbole symbole, int nbLigne) throws AnalyseSemantiqueException {
        if (variables.containsKey(s))
            throw new AnalyseSemantiqueException("Il existe déjà une variable avec le nom " + s, nbLigne);
        if (fonctions.containsKey(s))
            throw new AnalyseSemantiqueException("Double déclaration de la fonction " + s, nbLigne);
        fonctions.put(s, symbole);
    }

    public Symbole identifierFonction(String id, int nbLigne) throws AnalyseSemantiqueException {
        if (fonctions.containsKey(id)) {
            return fonctions.get(id);
        }
        throw new AnalyseSemantiqueException("La fonction " + id + " n'a pas été declaré", nbLigne);
    }

    public int getDecalage(String id, int nbLigne) throws AnalyseSemantiqueException {
        int place = 0;
        for (String s : variables.keySet()) {
            if (s.equals(id)) {
                return place;
            }
            place += variables.get(s).getTaille();
        }
        throw new AnalyseSemantiqueException("La variable " + id + " n'a pas été declaré", nbLigne);
    }

    public String toMIPSSegmentData() { // appelez cette fonctions pendant la génération du segment .data dans Programme.toMIPS()
        StringBuilder sb = new StringBuilder();
        for (ConstanteChaine c : cstChaine)
            sb.append(c.toMIPSSegmentData());
        return sb.toString();
    }

    public int getTailleZoneVariables() {
        return tailleZoneVariables;
    }

    public int getFreeReturn() {
        return freeReturn;
    }

    public void setFreeReturn(int nbLigne) {
        this.freeReturn = nbLigne;
    }

    public int getTypeFreeReturn() {
        return typeFreeReturn;
    }

    public void setTypeFreeReturn(int type) {
        this.typeFreeReturn = type;
    }
}

