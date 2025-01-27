package zoot.tds.symboles;

import zoot.analyse.CodesLexicaux;

public class TypeBooleen implements Type{
    @Override
    public int getTaille() {
        return 1;
    }

    @Override
    public int getType() {
        return CodesLexicaux.BOOLEEN;
    }

    @Override
    public boolean concord(Type t) {
        return t.getType() == CodesLexicaux.BOOLEEN;
    }
}
