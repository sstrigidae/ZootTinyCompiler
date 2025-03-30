package zoot.tds.symboles;

import zoot.analyse.CodesLexicaux;
import zoot.exceptions.AnalyseSyntaxiqueException;

public class Signature {
    private final String id;
    private final Type type;
    private final int nbParams;

    public Signature(String id, int nbParams, int type) {
        this.id = id;
        this.nbParams = nbParams;
        switch (type)
        {
            case CodesLexicaux.ENTIER:
                this.type = new TypeEntier();
                break;
            case CodesLexicaux.BOOLEEN:
                this.type = new TypeBooleen();
                break;
            default:
                throw new AnalyseSyntaxiqueException("Type de fonction inconnu");
        }
    }

    public String getId() {
        return id;
    }

    public Type getType() {
        return type;
    }

    public int getTaille() {
        return type.getTaille();
    }

    public int getTypeSymbole() {
        return type.getType();
    }

    public int getNbParams() {
        return nbParams;
    }
}
