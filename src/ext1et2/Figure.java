package ext1et2;

public enum Figure {

    /**
     * Représente la figure (forme) d'une base.Carte : ovale , triangle ...
     */
    losange('L'),
    ovale('O'),
    rectangle('R');

    private char abreviation ;
    private Figure(char a) {
        this.abreviation = a ;
    }
    public char getAbreviation() {
        return this.abreviation ;
    }

}
