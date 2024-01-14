package ext_5;

public enum Texture {

    /**
     * Représente la texture d'une base.Carte : pleine , à pois...
     */
    pleine('P'),
    vide('V'),
    rayure('R');

    private char abreviation;

    private Texture(char a) {
        this.abreviation = a;
    }

    public char getAbreviation() {
        return this.abreviation;

    }
}
