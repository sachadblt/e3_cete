public enum Couleur {

    /**
     * Représente la couleur d'une Carte : jaune, rouge ...
     * En plus de donner une liste énumérative des couleurs possibles,
     * cette enumération doit permettre à la méthode toString d'une Carte de réaliser un affichage en couleur.
     *//*
    rouge("\u001B[31m"),
    jaune("\u001B[33m"),
    vert("\u001B[32m"),
    bleu("\u001B[34m");*/
    NOIR("\u001B[30m"),
    ROUGE("\u001B[31m"),
    VERT("\u001B[32m"),
    JAUNE("\u001B[33m"),
    BLEU("\u001B[34m"),
    MAGENTA("\u001B[35m"),
    CYAN("\u001B[36m"),
    BLANC("\u001B[37m"),
    RESET("\u001B[0m"),

    BOLD_NOIR("\u001B[1;30m"),
    BOLD_ROUGE("\u001B[1;31m"),
    BOLD_VERT("\u001B[1;32m"),
    BOLD_JAUNE("\u001B[1;33m"),
    BOLD_BLEU("\u001B[1;34m"),
    BOLD_MAGENTA("\u001B[1;35m"),
    BOLD_CYAN("\u001B[1;36m"),
    BOLD_BLANC("\u001B[1;37m"),

    BACKGROUND_NOIR("\u001B[40m"),
    BACKGROUND_ROUGE("\u001B[41m"),
    BACKGROUND_VERT("\u001B[42m"),
    BACKGROUND_JAUNE("\u001B[43m"),
    BACKGROUND_BLEU("\u001B[44m"),
    BACKGROUND_MAGENTA("\u001B[45m"),
    BACKGROUND_CYAN("\u001B[46m"),
    BACKGROUND_BLANC("\u001B[47m");


    private String abreviation;

    private Couleur(String a) {
        this.abreviation = a;
    }

    public String getAbreviation() {
        return this.abreviation;
    }
}
