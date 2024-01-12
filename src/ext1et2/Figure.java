package ext1et2;

public enum Figure {

    /**
     * Représente la figure (forme) d'une base.Carte : ovale , triangle ...
     */
    losange('L'),
    ovale('O'),
    rectangle('R'),
    CARRE('C'),
    TRIANGLE('T'),
    ETOILE('E'),
    HEXAGONE('H'),
    PENTAGONE('P'),
    FLECHE('F'),
    SPHERE('S'),
    ARC('A');

    private char abreviation ;
    private Figure(char a) {
        this.abreviation = a ;
    }
    public char getAbreviation() {
        return this.abreviation ;
    }

}
