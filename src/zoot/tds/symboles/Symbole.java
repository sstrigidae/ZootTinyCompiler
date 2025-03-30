package zoot.tds.symboles;

import zoot.analyse.CodesLexicaux;
import zoot.exceptions.AnalyseSyntaxiqueException;

public class Symbole {
    private final String id;
    private final Type type;
    private int decalage = -1;
    private final boolean isLocal;

    public Symbole(String id, int type, boolean local) {
        this.id = id;
        switch (type)
        {
            case CodesLexicaux.ENTIER:
                this.type = new TypeEntier();
                break;
            case CodesLexicaux.BOOLEEN:
                this.type = new TypeBooleen();
                break;
            default:
                throw new AnalyseSyntaxiqueException("Type de symbole inconnu");
        }
        this.isLocal = local;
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

    public int getDecalage() {
        return decalage;
    }

    public void setDecalage(int decalage) {
        this.decalage = decalage;
    }

    public boolean isLocal() {
        return isLocal;
    }
}
