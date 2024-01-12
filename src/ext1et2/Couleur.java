package ext1et2;

public enum Couleur {

    /**
     * Représente la couleur d'une base.Carte : jaune, rouge ...
     * En plus de donner une liste énumérative des couleurs possibles,
     * cette enumération doit permettre à la méthode toString d'une base.Carte de réaliser un affichage en couleur.
     *//*
    rouge("\u001B[31m"),
    jaune("\u001B[33m"),
    vert("\u001B[32m"),
    bleu("\u001B[34m");*/
    //NOIR("\u001B[30m"),
    ROUGE("\u001B[31m"),
    //VERT("\u001B[32m"),
    JAUNE("\u001B[33m"),

    BLEU("\u001B[34m");
    /*
    MAGENTA("\u001B[35m"),
    CYAN("\u001B[36m");
    /*
    ROSE_CLAIR("\u001B[38;2;255;182;193m"),
    ROUGE_TOMATE("\u001B[38;2;255;99;71m"),
    ORANGE_BRULE("\u001B[38;2;255;69;0m"),
    JAUNE_SOUS_MARIN("\u001B[38;2;255;218;185m"),
    VERT_CHARTREUSE("\u001B[38;2;127;255;0m"),
    VERT_FOUGERE("\u001B[38;2;154;205;50m"),
    BLEU_CIEL("\u001B[38;2;173;216;230m"),
    BLEU_STEEL("\u001B[38;2;70;130;180m"),
    INDIGO("\u001B[38;2;75;0;130m"),
    VIOLET_FONCE("\u001B[38;2;148;0;211m"),
    TURQUOISE("\u001B[38;2;64;224;208m"),
    OLIVE("\u001B[38;2;128;128;0m"),
    CORAIL("\u001B[38;2;255;127;80m"),
    MARRON("\u001B[38;2;139;69;19m"),
    CHOCOLAT("\u001B[38;2;210;105;30m"),
    TAN("\u001B[38;2;210;180;140m"),
    AUBERGINE("\u001B[38;2;128;0;128m"),
    SAUMON("\u001B[38;2;250;128;114m"),
    LAVANDE("\u001B[38;2;230;230;250m"),
    PÊCHE("\u001B[38;2;255;218;185m"),
    CUIVRE("\u001B[38;2;184;115;51m"),;

     */



    private String abreviation;

    private Couleur(String a) {
        this.abreviation = a;
    }

    public String getAbreviation() {
        return this.abreviation;
    }
}
