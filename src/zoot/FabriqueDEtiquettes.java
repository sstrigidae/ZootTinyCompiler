package zoot;

public class FabriqueDEtiquettes {
    private static int compteur = 0;
    private static int compteurAppelsBool = 0;

    public static String nouvelleEtiquette() {
        return "etiquetteUnique" + (compteur++);
    }

    public static int nouvelleEtiquetteAppelBooleen() {
        return compteurAppelsBool++;
    }
}

