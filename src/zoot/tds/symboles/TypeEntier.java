package zoot.tds.symboles;

import zoot.analyse.CodesLexicaux;
import zoot.tds.TableDeSymboles;

public class TypeEntier implements Type {
    @Override
    public int getTaille() {
        return 4;
    }

    @Override
    public int getType() {
        return CodesLexicaux.ENTIER;
    }

    @Override
    public boolean concord(Type t) {
        return t.getType() == CodesLexicaux.ENTIER;
    }

    @Override
    public String toString() {
        return "entier";
    }
}
