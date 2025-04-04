package zoot.tds;

import zoot.arbre.expressions.ConstanteChaine;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.symboles.Signature;
import zoot.tds.symboles.Symbole;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TableDeSymboles {
    static final TableDeSymboles instance = new TableDeSymboles(); // singleton pattern
    protected ArrayList<ConstanteChaine> cstChaine = new ArrayList<>();
    protected ArrayList<HashMap<String, Symbole>> variables = new ArrayList<>();
    protected HashMap<String, Signature> fonctions = new HashMap<>();
    private final ArrayList<Integer> tailleZoneVariables = new ArrayList<>();
    private final ArrayList<Integer> tailleParametres = new ArrayList<>();
    private boolean isInFunction;

    private TableDeSymboles() {
        variables.add(new HashMap<>());
        tailleZoneVariables.add(0);
        tailleParametres.add(-12);
    }

    public static TableDeSymboles getInstance() {
        return instance;
    }

    public void ajouter(ConstanteChaine c) {
        cstChaine.add(c);
    }

    public void ajouter(String s, Symbole symbole, int nbLigne) throws AnalyseSemantiqueException {
        int blocIndex = symbole.isLocal() ? variables.size() - 1 : 0;
        if (variables.get(blocIndex).containsKey(s)) {
            throw new AnalyseSemantiqueException("Double déclaration de la variable " + s, nbLigne);
        }

        if (symbole.isParameter()) {
            symbole.setDecalage(tailleParametres.get(blocIndex));
            variables.get(blocIndex).put(s, symbole);

            int newSize = tailleParametres.get(blocIndex) - symbole.getTaille();
            tailleParametres.set(blocIndex, newSize);
        } else {
            symbole.setDecalage(tailleZoneVariables.get(blocIndex));
            variables.get(blocIndex).put(s, symbole);

            int newSize = tailleZoneVariables.get(blocIndex) + symbole.getTaille();
            tailleZoneVariables.set(blocIndex, newSize);
        }
    }

    public Symbole identifier(String id, int nbBloc, int nbLigne) throws AnalyseSemantiqueException {
        if (variables.get(nbBloc).containsKey(id))
            return variables.get(nbBloc).get(id);
        else if (variables.getFirst().containsKey(id))
            return variables.getFirst().get(id);
        throw new AnalyseSemantiqueException("Identification impossible: La variable " + id + " n'a pas été declaré", nbLigne);
    }

    public void ajouterFonction(String s, Signature signature, int nbLigne) throws AnalyseSemantiqueException {
        for (HashMap<String, Symbole> scope : variables) {
            if (scope.containsKey(s)) {
                throw new AnalyseSemantiqueException("Il existe déjà une variable avec le nom " + s, nbLigne);
            }
        }
        if (fonctions.containsKey(s)) {
            if (fonctions.get(s).getNbParams() == signature.getNbParams())
                throw new AnalyseSemantiqueException("Double déclaration de la fonction " + s, nbLigne);
        }
        String nom = s + "_" + signature.getNbParams();
        fonctions.put(nom, signature);
    }

    public Signature identifierFonction(String id, int nbParams, int nbLigne) throws AnalyseSemantiqueException {
        String nom = id + "_" + nbParams;
        for (Map.Entry<String, Signature> fonction : fonctions.entrySet()) {
            if (fonction.getKey().equals(nom) && fonction.getValue().getNbParams() == nbParams) {
                return fonction.getValue();
            }
        }
        throw new AnalyseSemantiqueException("La fonction " + nom + " n'a pas été declaré", nbLigne);
    }

    public int getDecalage(String id, int nbBloc, int nbLigne) throws AnalyseSemantiqueException {
        Symbole var;
        try {
            var = identifier(id, nbBloc, nbLigne);
        } catch (AnalyseSemantiqueException e) {
            throw new AnalyseSemantiqueException(e.getMessage(), nbLigne);
        }
        int decalage = var.getDecalage();
        if (decalage == -1) {
            throw new AnalyseSemantiqueException("getDecalage() impossible: variable " + id + " n'a pas été declaré", nbLigne);
        }
        return decalage;
    }

    public String toMIPSSegmentData() { // appelez cette fonctions pendant la génération du segment .data dans Programme.toMIPS()
        StringBuilder sb = new StringBuilder();
        for (ConstanteChaine c : cstChaine)
            sb.append(c.toMIPSSegmentData());
        return sb.toString();
    }

    public int getTailleZoneVariables() {
        return isInFunction ? tailleZoneVariables.getLast() : tailleZoneVariables.getFirst();
    }

    public int getTailleZoneVariablesBloc(int bloc) {
        return tailleZoneVariables.get(bloc);
    }

    public void enterBlock() {
        variables.add(new HashMap<>());
        tailleZoneVariables.add(0);
        tailleParametres.add(-12);
        isInFunction = true;
    }

    public void exitBlock() {
        isInFunction = false;
    }

    public boolean isInFunction() {
        return isInFunction;
    }

    public int getNbBloc() {
        return isInFunction ? variables.size() - 1 : 0;
    }
}
