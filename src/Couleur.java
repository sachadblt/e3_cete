public enum Couleur {

    /**
     * Représente la couleur d'une Carte : jaune, rouge ...
     * En plus de donner une liste énumérative des couleurs possibles,
     * cette enumération doit permettre à la méthode toString d'une Carte de réaliser un affichage en couleur.
     */
    rouge('r'),
    jaune('j'),
    vert('v'),
    bleu('b');

    private char abreviation;

    private Couleur(char a) {
        this.abreviation = a;
    }

    public char getAbreviation() {
        return this.abreviation;
    }
}
