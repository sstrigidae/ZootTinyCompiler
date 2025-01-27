package zoot.tds.symboles;

public interface Type {
    int getTaille();
    int getType();
    boolean concord(Type t);
}
