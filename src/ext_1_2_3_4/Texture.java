package ext_1_2_3_4;

public enum Texture {

    /**
     * Représente la texture d'une base.Carte : pleine , à pois...
     */
    abstrait('A'),
    boucle('B'),
    carreaux('C'),
    degrade('D'),
    entrelace('E'),
    feutre('F'),
    granuleux('G'),
    hachure('H'),
    irise('I'),
    lisse('L'),
    marbre('M'),
    nuageux('N'),
    ondule('O'),
    pleine('P'),
    quadrille('Q'),
    rayure('R'),
    sable('S'),
    vide('V'),
    tresse('T'),
    uni('U');


    private char abreviation;

    private Texture(char a) {
        this.abreviation = a;
    }

    public char getAbreviation() {
        return this.abreviation;

    }
}
