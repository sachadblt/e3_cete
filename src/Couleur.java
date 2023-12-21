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
    CYAN("\u001B[36m");



    private String abreviation;

    private Couleur(String a) {
        this.abreviation = a;
    }

    public String getAbreviation() {
        return this.abreviation;
    }
}
