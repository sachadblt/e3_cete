package ext_1_2_3_4;

public enum Figure {

    /**
     * Représente la figure (forme) d'une base.Carte : ovale , triangle ...
     */
    ARC('A'),
    BANDE('B'),
    CARRE('C'),
    DIAMANT('D'),
    ETOILE('E'),
    FLECHE('F'),
    GRILLE('G'),
    HEXAGONE('H'),
    IRIS('I'),
    losange('L'),
    METEORE('M'),
    NUAGE('N'),
    ovale('O'),
    PENTAGONE('P'),
    QUILLE('Q'),
    rectangle('R'),
    SPHERE('S'),
    TRIANGLE('T'),
    VORTEX('V'),
    ZIGZAG('Z');




    private char abreviation ;
    private Figure(char a) {
        this.abreviation = a ;
    }
    public char getAbreviation() {
        return this.abreviation ;
    }

}
