package zoot.tds.symboles;

import zoot.analyse.CodesLexicaux;

public class TypeBooleen implements Type{
    @Override
    public int getTaille() {
        return 4;
    }

    @Override
    public int getType() {
        return CodesLexicaux.BOOLEEN;
    }

    @Override
    public boolean concord(Type t) {
        return t.getType() == CodesLexicaux.BOOLEEN;
    }

    @Override
    public String toString() {
        return "booleen";
    }
}
