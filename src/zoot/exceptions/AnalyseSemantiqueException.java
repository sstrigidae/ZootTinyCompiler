package zoot.exceptions;

public class AnalyseSemantiqueException extends RuntimeException {
    public AnalyseSemantiqueException(String message, int line) {
        super("ERREUR SEMANTIQUE : ligne " + line + "\n\t" + message);
    }
}
