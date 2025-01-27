package zoot.exceptions;

public class AnalyseSemantiqueException extends RuntimeException {
    public AnalyseSemantiqueException(String message) {
        super("ERREUR SEMANTIQUE :\n\t" + message);
    }
}
