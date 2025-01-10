package zoot;

public class FabriqueDEtiquettes {
    private static int counter = 0;

    public static String nouvelleEtiquette() {
        return "etiquetteUnique" + (counter++);
    }
}

