package ext_1_2_3_4;

/**
 * La classe base.Jeu permet de faire des parties du jeu "E3Cète" soit avec un humain, soit avec un ordinateur.
 * <p>
 * Règles :
 * <p>
 * - On possède un paquet de cartes qui représentent entre une et trois figures (losange, carre ou ovale), une texture
 * (vide, hachuré ou plein) et une couleur (rouge, jaune ou bleu). La cardinalité des énumérations est fixée à 3 pour cette partie 2 de la SAE uniquement.
 * <p>
 * - Une table 3x3 permet de stocker 9 cartes. Au début de la partie, on dispose 9 cartes sur la table, piochées sur le dessus du paquet.
 * <p>
 * - A chaque tour, le joueur doit essayer de trouver un E3C.
 * <p>
 * - Le joueur doit désigner trois cartes par leurs coordonnées.
 * - Si ces cartes forment un E3C, il gagne trois points sur son score.
 * - Si ce n'est pas un E3C, il perd 1 point sur son score.
 * <p>
 * - Les trois cartes sont remplacées par de nouvelles cartes piochées dans le paquet.
 * <p>
 * - La partie se termine quand il n'y a plus de cartes dans le paquet (même s'il reste des cartes sur la table).
 * <p>
 * On a donc besoin :
 * <p>
 * - D'un paquet pour stocker toutes les cartes et avoir une pioche.
 * - D'une table.
 * - De quoi stocker le score du joueur (humain ou ordinateur).
 */
public class Jeu {

    private int score;
    private Paquet paquet;
    private Table table;
    private int xc;
    private int hauteur;
    private int largeur;


    /**
     * Action :
     * - Initialise le jeu "E3Cète" en initialisant le score du joueur, le paquet et la table.
     * - La table doit être remplie.
     */

    public Jeu() {
        do {
            System.out.println("des ensembles de combien de carte voulez vous faire?(max 20) ");
            this.xc = Ut.saisirEntier();
        } while (this.xc < 1 || this.xc > 20);
        do {
            System.out.println("Hauteur de la table (minimun 3, max 20) :");
            this.hauteur = Ut.saisirEntier();
            System.out.println("Largeur de la table (minimun 3, max 20) :");
            this.largeur = Ut.saisirEntier();
        } while (hauteur < 3||largeur<3||(largeur*hauteur)<this.xc || hauteur > 20||largeur>20);

        this.score = 0;
        Couleur[] c = new Couleur[this.xc];
        Texture[] t = new Texture[this.xc];
        Figure[] f = new Figure[this.xc];

        for (int i = 0; i < this.xc; i++) {
            c[i] = Couleur.values()[i];
            t[i] = Texture.values()[i];
            f[i] = Figure.values()[i];

        }

        this.paquet = new Paquet(c, this.xc, f, t);
        paquet.melanger();
        this.table = new Table(hauteur, largeur);
        this.table.ajoutCarte(paquet.piocher(table.getTaille()));
    }

    /**
     * Action : Pioche autant de cartes qu'il y a de numéros de cartes dans le tableau numerosDeCartes et les place
     * aux positions correspondantes sur la table.
     */

    public void piocherEtPlacerNouvellesCartes(int[] numerosDeCartes) {
        for (int i = 0; i < numerosDeCartes.length; i++) {
            table.ajoutPrecis(numerosDeCartes[i], paquet.piocher(1)[0]);
        }
    }

    public void piocherEtPlacerNull(int[] numerosDeCartes) {
        for (int i = 0; i < numerosDeCartes.length; i++) {
            table.ajoutNull(numerosDeCartes[i]);
        }
    }

    /**
     * Action : Ré-initialise les données et variables du jeu afin de rejouer une nouvelle partie.
     */

    public void resetJeu() {
        char reponse_P;
        do{
            System.out.println("Voulez vous changer les paramètres du jeu ? (o = oui/n = non)");
            reponse_P = Ut.saisirCaractere();
            if(reponse_P=='o'){
                do {
                    System.out.println("des ensembles de combien de carte voulez vous faire?");
                    this.xc = Ut.saisirEntier();
                } while (this.xc < 1 || this.xc >= 20);
                do {
                    System.out.println("Hauteur de la table (minimun 3) :");
                    this.hauteur = Ut.saisirEntier();
                    System.out.println("Largeur de la table (minimun 3) :");
                    this.largeur = Ut.saisirEntier();
                } while (hauteur < 3||largeur<3||(largeur*hauteur)<this.xc);
            }
        }while ((reponse_P!='o')&&(reponse_P!='n'));

        Couleur[] c = new Couleur[this.xc];
        Texture[] t = new Texture[this.xc];
        Figure[] f = new Figure[this.xc];

        for (int i = 0; i < this.xc; i++) {
            c[i] = Couleur.values()[i];
            t[i] = Texture.values()[i];
            f[i] = Figure.values()[i];

        }

        paquet.indice = Paquet.getNombreCartesAGenerer(c, this.xc, f, t);
        paquet.melanger();
        this.score = 0;

        this.table = new Table(hauteur, largeur);
        this.table.ajoutCarte(paquet.piocher(table.getTaille()));

    }

    public static boolean figureE3C(Carte[] cartes) {

        int nbidentitique = 0;
        for (int i = 0; i < cartes.length - 1; i++) {
            if (cartes[i].getFigure() == cartes[i + 1].getFigure()) {
                nbidentitique++;
            }

        }
        if (nbidentitique == cartes.length - 1) {
            return true;
        }
        for (int j = 0; j < cartes.length; j++) {
            for (int v = 0; v < cartes.length; v++) {
                if (j != v && cartes[j].getFigure() == cartes[v].getFigure()) {
                    return false;
                }
            }
        }


        return true;
    }

    public static boolean couleurE3C(Carte[] cartes) {

        int nbidentitique = 0;
        for (int i = 0; i < cartes.length - 1; i++) {
            if (cartes[i].getCouleur() == cartes[i + 1].getCouleur()) {
                nbidentitique++;
            }

        }
        if (nbidentitique == cartes.length - 1) {
            return true;
        }
        for (int j = 0; j < cartes.length; j++) {
            for (int v = 0; v < cartes.length; v++) {
                if (j != v && cartes[j].getCouleur() == cartes[v].getCouleur()) {
                    return false;
                }
            }
        }


        return true;
    }

    public static boolean textureE3C(Carte[] cartes) {

        int nbidentitique = 0;
        for (int i = 0; i < cartes.length - 1; i++) {
            if (cartes[i].getTexture() == cartes[i + 1].getTexture()) {
                nbidentitique++;
            }

        }
        if (nbidentitique == cartes.length - 1) {
            return true;
        }
        for (int j = 0; j < cartes.length; j++) {
            for (int v = 0; v < cartes.length; v++) {
                if (j != v && cartes[j].getTexture() == cartes[v].getTexture()) {
                    return false;
                }
            }
        }


        return true;
    }

    public static boolean nbFigureE3C(Carte[] cartes) {

        int nbidentitique = 0;
        for (int i = 0; i < cartes.length - 1; i++) {
            if (cartes[i].getNbFigures() == cartes[i + 1].getNbFigures()) {
                nbidentitique++;
            }

        }
        if (nbidentitique == cartes.length - 1) {
            return true;
        }
        for (int j = 0; j < cartes.length; j++) {
            for (int v = 0; v < cartes.length; v++) {
                if (j != v && cartes[j].getNbFigures() == cartes[v].getNbFigures()) {
                    return false;
                }
            }
        }


        return true;
    }

    /**
     * Résullat : Vrai si les cartes passées en paramètre forment un E3C.
     */

    public static boolean estUnExC(Carte[] cartes) {
        return nbFigureE3C(cartes) && couleurE3C(cartes) && textureE3C(cartes) && figureE3C(cartes);
    }


    /**
     * Action : Recherche un E3C parmi les cartes disposées sur la table.
     * Résullat :
     * - Si un E3C existe, un tableau contenant les numéros de cartes (de la table) qui forment un E3C.
     * - Sinon, la valeur null.
     */

    public int[] testEtConverti(Carte[] aTest) {
        int[] t = new int[this.xc];
        if (!tabContientNull(aTest)) {
            if (lesCartesSontDiff(aTest)) {
                if (estUnExC(aTest)) {

                    for (int z = 0; z < this.xc; z++) {
                        Carte c1 = aTest[z];
                        for (int y = 1; y <= this.table.getTaille(); y++) {
                            if (this.table.getCarte(y) != null) {
                                if (c1.compareTo(this.table.getCarte(y)) == 0) {
                                    t[z] = y;
                                    y = this.table.getTaille();
                                }
                            }
                        }
                    }
                    return t;
                }

            }
        }
        return null;
    }


    /**
     * Action : Recherche un E3C parmi les cartes disposées sur la table.
     * Résullat :
     * - Si un E3C existe, un tableau contenant les numéros de cartes (de la table) qui forment un E3C.
     * - Sinon, la valeur null.
     */

    public int[] chercherE3CSurTableOrdinateur() {
        Carte[] aTest = new Carte[this.xc];
        int[] t = new int[this.xc];
        for (int i = 0; i < table.getTaille(); i++) {
            for (int p = i + 1; p < table.getTaille(); p++) {
                if (this.xc >= 3) {
                    for (int v = p + 1; v < table.getTaille(); v++) {
                        if (this.xc >= 4) {


                            for (int x = v + 1; x < table.getTaille(); x++) {
                                if (this.xc >= 5) {


                                    for (int a = x + 1; a < table.getTaille(); a++) {

                                        if (this.xc >= 6) {


                                            for (int b = a + 1; b < table.getTaille(); b++) {
                                                if (this.xc >= 7) {


                                                    for (int c = b + 1; c < table.getTaille(); c++) {
                                                        if (this.xc >= 8) {


                                                            for (int d = c + 1; d < table.getTaille(); d++) {
                                                                if (this.xc >= 9) {

                                                                    for (int e = d + 1; e < table.getTaille(); e++) {
                                                                        if (this.xc >= 10) {


                                                                            for (int f = e + 1; f < table.getTaille(); f++) {
                                                                                if (this.xc >= 11) {


                                                                                    for (int g = f + 1; g < table.getTaille(); g++) {
                                                                                        if (this.xc >= 12) {


                                                                                            for (int h = g + 1; h < table.getTaille(); h++) {
                                                                                                if (this.xc >= 13) {


                                                                                                    for (int j = h + 1; j < table.getTaille(); j++) {
                                                                                                        if (this.xc >= 14) {

                                                                                                            for (int k = j + 1; k < table.getTaille(); k++) {
                                                                                                                if (this.xc >= 15) {

                                                                                                                    for (int l = k + 1; l < table.getTaille(); l++) {
                                                                                                                        if (this.xc >= 16) {

                                                                                                                            for (int m = l + 1; m < table.getTaille(); m++) {
                                                                                                                                if (this.xc >= 17) {

                                                                                                                                    for (int n = m + 1; n < table.getTaille(); n++) {
                                                                                                                                        if (this.xc >= 18) {

                                                                                                                                            for (int o = n + 1; p < table.getTaille(); o++) {
                                                                                                                                                if (this.xc >= 19) {

                                                                                                                                                    for (int q = o + 1; q < table.getTaille(); q++) {

                                                                                                                                                        if (this.xc >= 20) {

                                                                                                                                                            for (int r = q + 1; x < table.getTaille(); r++) {

                                                                                                                                                                aTest[0] = table.getCarte(i + 1);
                                                                                                                                                                aTest[1] = table.getCarte(p + 1);
                                                                                                                                                                aTest[2] = table.getCarte(v + 1);
                                                                                                                                                                aTest[3] = table.getCarte(x + 1);
                                                                                                                                                                aTest[4] = table.getCarte(a + 1);
                                                                                                                                                                aTest[5] = table.getCarte(b + 1);
                                                                                                                                                                aTest[6] = table.getCarte(c + 1);
                                                                                                                                                                aTest[7] = table.getCarte(d + 1);
                                                                                                                                                                aTest[8] = table.getCarte(e + 1);
                                                                                                                                                                aTest[9] = table.getCarte(f + 1);
                                                                                                                                                                aTest[10] = table.getCarte(g + 1);
                                                                                                                                                                aTest[11] = table.getCarte(h + 1);
                                                                                                                                                                aTest[12] = table.getCarte(j + 1);
                                                                                                                                                                aTest[13] = table.getCarte(k + 1);
                                                                                                                                                                aTest[14] = table.getCarte(l + 1);
                                                                                                                                                                aTest[15] = table.getCarte(m + 1);
                                                                                                                                                                aTest[16] = table.getCarte(n + 1);
                                                                                                                                                                aTest[17] = table.getCarte(o + 1);
                                                                                                                                                                aTest[18] = table.getCarte(q + 1);
                                                                                                                                                                aTest[19] = table.getCarte(r + 1);

                                                                                                                                                                if (testEtConverti(aTest) != null) {
                                                                                                                                                                    return testEtConverti(aTest);
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        aTest[0] = table.getCarte(i + 1);
                                                                                                                                                        aTest[1] = table.getCarte(p + 1);
                                                                                                                                                        aTest[2] = table.getCarte(v + 1);
                                                                                                                                                        aTest[3] = table.getCarte(x + 1);
                                                                                                                                                        aTest[4] = table.getCarte(a + 1);
                                                                                                                                                        aTest[5] = table.getCarte(b + 1);
                                                                                                                                                        aTest[6] = table.getCarte(c + 1);
                                                                                                                                                        aTest[7] = table.getCarte(d + 1);
                                                                                                                                                        aTest[8] = table.getCarte(e + 1);
                                                                                                                                                        aTest[9] = table.getCarte(f + 1);
                                                                                                                                                        aTest[10] = table.getCarte(g + 1);
                                                                                                                                                        aTest[11] = table.getCarte(h + 1);
                                                                                                                                                        aTest[12] = table.getCarte(j + 1);
                                                                                                                                                        aTest[13] = table.getCarte(k + 1);
                                                                                                                                                        aTest[14] = table.getCarte(l + 1);
                                                                                                                                                        aTest[15] = table.getCarte(m + 1);
                                                                                                                                                        aTest[16] = table.getCarte(n + 1);
                                                                                                                                                        aTest[17] = table.getCarte(o + 1);
                                                                                                                                                        aTest[18] = table.getCarte(q + 1);

                                                                                                                                                        if (testEtConverti(aTest) != null) {
                                                                                                                                                            return testEtConverti(aTest);
                                                                                                                                                        }

                                                                                                                                                    }
                                                                                                                                                }


                                                                                                                                                aTest[0] = table.getCarte(i + 1);
                                                                                                                                                aTest[1] = table.getCarte(p + 1);
                                                                                                                                                aTest[2] = table.getCarte(v + 1);
                                                                                                                                                aTest[3] = table.getCarte(x + 1);
                                                                                                                                                aTest[4] = table.getCarte(a + 1);
                                                                                                                                                aTest[5] = table.getCarte(b + 1);
                                                                                                                                                aTest[6] = table.getCarte(c + 1);
                                                                                                                                                aTest[7] = table.getCarte(d + 1);
                                                                                                                                                aTest[8] = table.getCarte(e + 1);
                                                                                                                                                aTest[9] = table.getCarte(f + 1);
                                                                                                                                                aTest[10] = table.getCarte(g + 1);
                                                                                                                                                aTest[11] = table.getCarte(h + 1);
                                                                                                                                                aTest[12] = table.getCarte(j + 1);
                                                                                                                                                aTest[13] = table.getCarte(k + 1);
                                                                                                                                                aTest[14] = table.getCarte(l + 1);
                                                                                                                                                aTest[15] = table.getCarte(m + 1);
                                                                                                                                                aTest[16] = table.getCarte(n + 1);
                                                                                                                                                aTest[17] = table.getCarte(o + 1);


                                                                                                                                                if (testEtConverti(aTest) != null) {
                                                                                                                                                    return testEtConverti(aTest);
                                                                                                                                                }


                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        aTest[0] = table.getCarte(i + 1);
                                                                                                                                        aTest[1] = table.getCarte(p + 1);
                                                                                                                                        aTest[2] = table.getCarte(v + 1);
                                                                                                                                        aTest[3] = table.getCarte(x + 1);
                                                                                                                                        aTest[4] = table.getCarte(a + 1);
                                                                                                                                        aTest[5] = table.getCarte(b + 1);
                                                                                                                                        aTest[6] = table.getCarte(c + 1);
                                                                                                                                        aTest[7] = table.getCarte(d + 1);
                                                                                                                                        aTest[8] = table.getCarte(e + 1);
                                                                                                                                        aTest[9] = table.getCarte(f + 1);
                                                                                                                                        aTest[10] = table.getCarte(g + 1);
                                                                                                                                        aTest[11] = table.getCarte(h + 1);
                                                                                                                                        aTest[12] = table.getCarte(j + 1);
                                                                                                                                        aTest[13] = table.getCarte(k + 1);
                                                                                                                                        aTest[14] = table.getCarte(l + 1);
                                                                                                                                        aTest[15] = table.getCarte(m + 1);
                                                                                                                                        aTest[16] = table.getCarte(n + 1);


                                                                                                                                        if (testEtConverti(aTest) != null) {
                                                                                                                                            return testEtConverti(aTest);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                aTest[0] = table.getCarte(i + 1);
                                                                                                                                aTest[1] = table.getCarte(p + 1);
                                                                                                                                aTest[2] = table.getCarte(v + 1);
                                                                                                                                aTest[3] = table.getCarte(x + 1);
                                                                                                                                aTest[4] = table.getCarte(a + 1);
                                                                                                                                aTest[5] = table.getCarte(b + 1);
                                                                                                                                aTest[6] = table.getCarte(c + 1);
                                                                                                                                aTest[7] = table.getCarte(d + 1);
                                                                                                                                aTest[8] = table.getCarte(e + 1);
                                                                                                                                aTest[9] = table.getCarte(f + 1);
                                                                                                                                aTest[10] = table.getCarte(g + 1);
                                                                                                                                aTest[11] = table.getCarte(h + 1);
                                                                                                                                aTest[12] = table.getCarte(j + 1);
                                                                                                                                aTest[13] = table.getCarte(k + 1);
                                                                                                                                aTest[14] = table.getCarte(l + 1);
                                                                                                                                aTest[15] = table.getCarte(m + 1);


                                                                                                                                if (testEtConverti(aTest) != null) {
                                                                                                                                    return testEtConverti(aTest);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        aTest[0] = table.getCarte(i + 1);
                                                                                                                        aTest[1] = table.getCarte(p + 1);
                                                                                                                        aTest[2] = table.getCarte(v + 1);
                                                                                                                        aTest[3] = table.getCarte(x + 1);
                                                                                                                        aTest[4] = table.getCarte(a + 1);
                                                                                                                        aTest[5] = table.getCarte(b + 1);
                                                                                                                        aTest[6] = table.getCarte(c + 1);
                                                                                                                        aTest[7] = table.getCarte(d + 1);
                                                                                                                        aTest[8] = table.getCarte(e + 1);
                                                                                                                        aTest[9] = table.getCarte(f + 1);
                                                                                                                        aTest[10] = table.getCarte(g + 1);
                                                                                                                        aTest[11] = table.getCarte(h + 1);
                                                                                                                        aTest[12] = table.getCarte(j + 1);
                                                                                                                        aTest[13] = table.getCarte(k + 1);
                                                                                                                        aTest[14] = table.getCarte(l + 1);


                                                                                                                        if (testEtConverti(aTest) != null) {
                                                                                                                            return testEtConverti(aTest);
                                                                                                                        }
                                                                                                                    }
                                                                                                                }

                                                                                                                aTest[0] = table.getCarte(i + 1);
                                                                                                                aTest[1] = table.getCarte(p + 1);
                                                                                                                aTest[2] = table.getCarte(v + 1);
                                                                                                                aTest[3] = table.getCarte(x + 1);
                                                                                                                aTest[4] = table.getCarte(a + 1);
                                                                                                                aTest[5] = table.getCarte(b + 1);
                                                                                                                aTest[6] = table.getCarte(c + 1);
                                                                                                                aTest[7] = table.getCarte(d + 1);
                                                                                                                aTest[8] = table.getCarte(e + 1);
                                                                                                                aTest[9] = table.getCarte(f + 1);
                                                                                                                aTest[10] = table.getCarte(g + 1);
                                                                                                                aTest[11] = table.getCarte(h + 1);
                                                                                                                aTest[12] = table.getCarte(j + 1);
                                                                                                                aTest[13] = table.getCarte(k + 1);

                                                                                                                if (testEtConverti(aTest) != null) {
                                                                                                                    return testEtConverti(aTest);
                                                                                                                }
                                                                                                            }
                                                                                                        }

                                                                                                        aTest[0] = table.getCarte(i + 1);
                                                                                                        aTest[1] = table.getCarte(p + 1);
                                                                                                        aTest[2] = table.getCarte(v + 1);
                                                                                                        aTest[3] = table.getCarte(x + 1);
                                                                                                        aTest[4] = table.getCarte(a + 1);
                                                                                                        aTest[5] = table.getCarte(b + 1);
                                                                                                        aTest[6] = table.getCarte(c + 1);
                                                                                                        aTest[7] = table.getCarte(d + 1);
                                                                                                        aTest[8] = table.getCarte(e + 1);
                                                                                                        aTest[9] = table.getCarte(f + 1);
                                                                                                        aTest[10] = table.getCarte(g + 1);
                                                                                                        aTest[11] = table.getCarte(h + 1);
                                                                                                        aTest[12] = table.getCarte(j + 1);


                                                                                                        if (testEtConverti(aTest) != null) {
                                                                                                            return testEtConverti(aTest);
                                                                                                        }
                                                                                                    }
                                                                                                }

                                                                                                aTest[0] = table.getCarte(i + 1);
                                                                                                aTest[1] = table.getCarte(p + 1);
                                                                                                aTest[2] = table.getCarte(v + 1);
                                                                                                aTest[3] = table.getCarte(x + 1);
                                                                                                aTest[4] = table.getCarte(a + 1);
                                                                                                aTest[5] = table.getCarte(b + 1);
                                                                                                aTest[6] = table.getCarte(c + 1);
                                                                                                aTest[7] = table.getCarte(d + 1);
                                                                                                aTest[8] = table.getCarte(e + 1);
                                                                                                aTest[9] = table.getCarte(f + 1);
                                                                                                aTest[10] = table.getCarte(g + 1);
                                                                                                aTest[11] = table.getCarte(h + 1);


                                                                                                if (testEtConverti(aTest) != null) {
                                                                                                    return testEtConverti(aTest);
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        aTest[0] = table.getCarte(i + 1);
                                                                                        aTest[1] = table.getCarte(p + 1);
                                                                                        aTest[2] = table.getCarte(v + 1);
                                                                                        aTest[3] = table.getCarte(x + 1);
                                                                                        aTest[4] = table.getCarte(a + 1);
                                                                                        aTest[5] = table.getCarte(b + 1);
                                                                                        aTest[6] = table.getCarte(c + 1);
                                                                                        aTest[7] = table.getCarte(d + 1);
                                                                                        aTest[8] = table.getCarte(e + 1);
                                                                                        aTest[9] = table.getCarte(f + 1);
                                                                                        aTest[10] = table.getCarte(g + 1);


                                                                                        if (testEtConverti(aTest) != null) {
                                                                                            return testEtConverti(aTest);
                                                                                        }
                                                                                    }
                                                                                }

                                                                                aTest[0] = table.getCarte(i + 1);
                                                                                aTest[1] = table.getCarte(p + 1);
                                                                                aTest[2] = table.getCarte(v + 1);
                                                                                aTest[3] = table.getCarte(x + 1);
                                                                                aTest[4] = table.getCarte(a + 1);
                                                                                aTest[5] = table.getCarte(b + 1);
                                                                                aTest[6] = table.getCarte(c + 1);
                                                                                aTest[7] = table.getCarte(d + 1);
                                                                                aTest[8] = table.getCarte(e + 1);
                                                                                aTest[9] = table.getCarte(f + 1);


                                                                                if (testEtConverti(aTest) != null) {
                                                                                    return testEtConverti(aTest);
                                                                                }
                                                                            }
                                                                        }
                                                                        aTest[0] = table.getCarte(i + 1);
                                                                        aTest[1] = table.getCarte(p + 1);
                                                                        aTest[2] = table.getCarte(v + 1);
                                                                        aTest[3] = table.getCarte(x + 1);
                                                                        aTest[4] = table.getCarte(a + 1);
                                                                        aTest[5] = table.getCarte(b + 1);
                                                                        aTest[6] = table.getCarte(c + 1);
                                                                        aTest[7] = table.getCarte(d + 1);
                                                                        aTest[8] = table.getCarte(e + 1);

                                                                        if (testEtConverti(aTest) != null) {
                                                                            return testEtConverti(aTest);
                                                                        }


                                                                    }
                                                                }
                                                                aTest[0] = table.getCarte(i + 1);
                                                                aTest[1] = table.getCarte(p + 1);
                                                                aTest[2] = table.getCarte(v + 1);
                                                                aTest[3] = table.getCarte(x + 1);
                                                                aTest[4] = table.getCarte(a + 1);
                                                                aTest[5] = table.getCarte(b + 1);
                                                                aTest[6] = table.getCarte(c + 1);
                                                                aTest[7] = table.getCarte(d + 1);


                                                                if (testEtConverti(aTest) != null) {
                                                                    return testEtConverti(aTest);
                                                                }
                                                            }

                                                        }

                                                        aTest[0] = table.getCarte(i + 1);
                                                        aTest[1] = table.getCarte(p + 1);
                                                        aTest[2] = table.getCarte(v + 1);
                                                        aTest[3] = table.getCarte(x + 1);
                                                        aTest[4] = table.getCarte(a + 1);
                                                        aTest[5] = table.getCarte(b + 1);
                                                        aTest[6] = table.getCarte(c + 1);


                                                        if (testEtConverti(aTest) != null) {
                                                            return testEtConverti(aTest);
                                                        }
                                                    }

                                                }

                                                aTest[0] = table.getCarte(i + 1);
                                                aTest[1] = table.getCarte(p + 1);
                                                aTest[2] = table.getCarte(v + 1);
                                                aTest[3] = table.getCarte(x + 1);
                                                aTest[4] = table.getCarte(a + 1);
                                                aTest[5] = table.getCarte(b + 1);


                                                if (testEtConverti(aTest) != null) {
                                                    return testEtConverti(aTest);
                                                }
                                            }
                                        }

                                        aTest[0] = table.getCarte(i + 1);
                                        aTest[1] = table.getCarte(p + 1);
                                        aTest[2] = table.getCarte(v + 1);
                                        aTest[3] = table.getCarte(x + 1);
                                        aTest[4] = table.getCarte(a + 1);


                                        if (testEtConverti(aTest) != null) {
                                            return testEtConverti(aTest);
                                        }
                                    }
                                }

                                aTest[0] = table.getCarte(i + 1);
                                aTest[1] = table.getCarte(p + 1);
                                aTest[2] = table.getCarte(v + 1);
                                aTest[3] = table.getCarte(x + 1);


                                if (testEtConverti(aTest) != null) {
                                    return testEtConverti(aTest);
                                }
                            }
                        }
                        aTest[0] = table.getCarte(i + 1);
                        aTest[1] = table.getCarte(p + 1);
                        aTest[2] = table.getCarte(v + 1);


                        if (testEtConverti(aTest) != null) {
                            return testEtConverti(aTest);
                        }
                    }
                }
                aTest[0] = table.getCarte(i + 1);
                aTest[1] = table.getCarte(p + 1);


                if (testEtConverti(aTest) != null) {
                    return testEtConverti(aTest);
                }
            }
        }


        return null;
    }

    public boolean tabContientNull(Carte[] tab) {
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == null) {
                return true;
            }
        }
        return false;
    }
    public static boolean lesCartesSontDiff(Carte[] cartes) {
        for (int i = 0; i < cartes.length; i++) {
            for (int p = 0; p < cartes.length; p++) {
                if (i != p && cartes[i].compareTo(cartes[p]) == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean carteDiff(int[] carteAleatoire) {
        for (int i = 0; i < carteAleatoire.length; i++) {
            for (int p = 0; p < carteAleatoire.length; p++) {
                if (i != p && carteAleatoire[i] == carteAleatoire[p]) {
                    return false;
                }

            }
        }
        return true;
    }

    /**
     * Action : Sélectionne alétoirement trois cartes sur la table.
     * La sélection ne doit pas contenir de doublons
     * Résullat : un tableau contenant les numéros des cartes sélectionnées alétaoirement
     */

    public int[] selectionAleatoireDeCartesOrdinateur() {
        int nbCartes = this.xc;
        int[] cartesSelectionnees = new int[nbCartes];

        do {
            for (int i = 0; i < cartesSelectionnees.length; i++) {
                cartesSelectionnees[i] = Ut.randomMinMax(1, table.getTaille());
            }
        } while (!carteDiff(cartesSelectionnees));


        if (paquet.estVide()) {
            for (int i = 0; i < nbCartes; i++) {
                int indexCarte = table.indexCarteAleatoire();
                while (indexCarte == -1) {
                    indexCarte = table.indexCarteAleatoire();
                }
                cartesSelectionnees[i] = indexCarte + 1; // Ajoute 1 pour obtenir le numéro de carte
                table.ajoutPrecis(indexCarte + 1, null);
            }
        }

        return cartesSelectionnees;
    }

    /**
     * Résulat : Vrai si la partie en cours est terminée.
     */

    public boolean partieEstTerminee() {
        if (paquet.estVide() && chercherE3CSurTableOrdinateur() == null) {
            return true;
        }
        return false;
    }

    /**
     * Action : Fait jouer un tour à un joueur humain.
     * La base.Table et le score du joueur sont affichés.
     * Le joueur sélectionne 3 cartes.
     * - Si c'est un E3C, il gagne trois points.
     * - Sinon, il perd un point.
     * Les cartes sélectionnées sont remplacées.
     * Divers messages d'informations doivent être affichés pour l'ergonomie.
     */

    public void jouerTourHumain() {
        System.out.println("\u001B[38;2;148;0;211m" + "                ******");
        System.out.println("Votre score :   * " + this.score + " *");
        System.out.println("                ******" + "\u001B[0m");
        System.out.println(table);
        int[] numeroCartesSelectionnees = table.selectionnerCartesJoueur(this.xc);
        Carte[] cartesSelectionnees = new Carte[this.xc];
        for (int i = 0; i < this.xc; i++) {
            cartesSelectionnees[i] = this.table.getCarte(numeroCartesSelectionnees[i]);
        }
        table.afficherSelection(numeroCartesSelectionnees);
        if (estUnExC(cartesSelectionnees)) {
            this.score += this.xc;
            System.out.println("\u001B[32m" + "Bravo ! Vous gagne " + this.xc + " points !" + "\u001B[0m");
        } else {
            this.score -= this.xc / 3;
            System.out.println("\u001B[31m" + "Oh non... vous perdez " + this.xc / 3 + " point..." + "\u001B[0m");
        }
        System.out.println("Remplacement des cartes...");
        piocherEtPlacerNouvellesCartes(numeroCartesSelectionnees);
        System.out.println("Cartes restantes : " + paquet.indice);
    }

    /**
     * Action : Fait jouer une partie à un joueur humain.
     * A la fin, le score final du joueur est affiché.
     */

    public void jouerHumain() {
        while (!partieEstTerminee()) {
            jouerTourHumain();
        }
        System.out.println("Partie finie avec un score de " + this.score + "   👍👍👍");
    }

    /**
     * Action : Fait jouer un tour à l'ordinateur.
     * La base.Table et le score de l'ordinateur sont affichés.
     * L'ordinateur sélectionne des cartes :
     * - L'ordinateur essaye toujours de trouver un E3C sur la table. S'il en trouve un, il gagne donc trois points.
     * - S'il n'en trouve pas, il se rabat sur 3 cartes sélectionnées aléatoirement et perd un point.
     * Les cartes sélectionnées sont remplacées.
     * Divers messages d'informations doivent être affichés pour l'ergonomie.
     */

    public void joueurTourOrdinateur() {
        System.out.println("\u001B[38;2;148;0;211m" + "                    ******");
        System.out.println("Score de l'Ordi :   * " + this.score + " *");
        System.out.println("                    ******" + "\u001B[0m");
        System.out.println(table);
        int[] numeroCartesSelectionnees = new int[this.xc];
        Carte[] cartesSelectionnees = new Carte[this.xc];

        if (chercherE3CSurTableOrdinateur() != null) {
            numeroCartesSelectionnees = chercherE3CSurTableOrdinateur();

            for (int i = 0; i < this.xc; i++) {
                cartesSelectionnees[i] = this.table.getCarte(numeroCartesSelectionnees[i]);
            }
            table.afficherSelection(numeroCartesSelectionnees);

            if (estUnExC(cartesSelectionnees)) {
                this.score += this.xc;
                System.out.println("\u001B[32m" + "Bravo ! L'Ordi gagne " + this.xc + " points !" + "\u001B[0m");
            }
            if (paquet.indice == 0) {
                System.out.println("Remplacement des cartes...");
                piocherEtPlacerNull(numeroCartesSelectionnees);
            }

        } else {
            numeroCartesSelectionnees = selectionAleatoireDeCartesOrdinateur();
            for (int i = 0; i < this.xc; i++) {
                cartesSelectionnees[i] = this.table.getCarte(numeroCartesSelectionnees[i]);
            }
            table.afficherSelection(numeroCartesSelectionnees);
            this.score -= this.xc / 3;
            System.out.println("\u001B[31m" + "Oh non... l'Ordi perd " + this.xc / 3 + " point..." + "\u001B[0m");
        }
        if (paquet.indice != 0) {
            System.out.println("Remplacement des cartes...");
            piocherEtPlacerNouvellesCartes(numeroCartesSelectionnees);
        }

        System.out.println("Cartes restantes : " + paquet.indice);

    }

    /**
     * Action : Fait jouer une partie à l'ordinateur.
     * Une pause est faite entre chaque tour (500 ms ou plus) afin de pouvoir observer la progression de l'ordinateur.
     * A la fin, le score final de l'ordinateur est affiché.
     * Rappel : base.Ut.pause(temps) permet de faire une pause de "temps" millisecondes
     */

    public void jouerOrdinateur() {
        while (!partieEstTerminee()) {
            joueurTourOrdinateur();
            //Ut.pause(500);
        }
        System.out.println("Partie finie avec un score de " + this.score + "   👍👍👍");
    }

    /**
     * Action : Permet de lancer des parties de "E3Cète" au travers d'un menu.
     * Le menu permet au joueur de sélectionner une option parmi :
     * - humain : lance une partie avec un joueur humain
     * - ordinateur : lance une partie avec un ordinateur
     * - terminer : arrête le programme.
     * Après la fin de chaque partie, les données de jeu sont ré-initialisées et le menu est ré-affiché
     * (afin de faire une nouvelle sélection).
     * Les erreurs de saisie doivent être gérées (si l'utilisateur sélectionne une option inexistante).
     * Divers messages d'informations doivent être affichés pour l'ergonomie.
     */

    public void jouer() {
        int reponse1;
        do {
            System.out.println("Nouvelle partie, que voulez-vous faire ?");
            System.out.println("\u001B[38;2;128;0;128m" + "(1)" + "\u001B[0m" + " ***** Jouer");
            System.out.println("\u001B[38;2;128;0;128m" + "(2)" + "\u001B[0m" + " ***** Laisser l'Ordi jouer");
            System.out.println("\u001B[38;2;128;0;128m" + "(3)" + "\u001B[0m" + " ***** Regle");
            System.out.println("\u001B[38;2;128;0;128m" + "(4)" + "\u001B[0m" + " ***** Quitter");
            do {
                reponse1 = Ut.saisirEntier();
            } while (reponse1 != 1 && reponse1 != 2 && reponse1 != 3 && reponse1 != 4);
            if (reponse1 == 1) {
                System.out.println("Vous avez sélectionné l'option (1) : Jouer");
                System.out.println("Préparez vous au lancement de la partie...");
                Ut.pause(1000);
                jouerHumain();
                resetJeu();
            } else if (reponse1 == 2) {
                System.out.println("Vous avez sélectionné l'option (2) : Laisser l'Ordi jouer");
                System.out.println("Préparez vous au lancement de la partie...");
                Ut.pause(1000);
                jouerOrdinateur();
                resetJeu();
            } else if (reponse1 == 3) {
                System.out.println();
                System.out.println("L objectif est de realiser des ensembles de x Cartes, notes E3C. Un ensemble de trois Cartes est un E3C si et seulement si : ");
                System.out.println("Pour chaque caracteristique, l’ensemble des x Cartes doivent etre toutes egales ou toutes differentes");
                System.out.println();
            }
        } while (reponse1 != 4);
        System.out.println("Vous avez sélectionné l'option (4) : Quitter");
        System.out.println("Au revoir 👋👋");
    }

    public void proba3CR() {

        double cr = 0;
        int nbR = 0;
        int v = 0;
        for (int j = 0; j < 100; j++) {
            for (int i = 0; i < 1000 + v; i++) {
                Paquet p = new Paquet(Couleur.values(), 3, Figure.values(), Texture.values());

                p.melanger();
                Table t = new Table(3, 3);
                t.ajoutCarte(p.piocher(t.getTaille()));
                for (int i1 = 1; i1 < 10; i1++) {
                    if (Couleur.ROUGE == t.getCarte(i1).getCouleur()) {
                        nbR++;
                    }
                }
                if (nbR == 3) {
                    cr++;

                }
                nbR = 0;

            }


            System.out.println("proba sur " + (1000 + v) + " essaie");
            System.out.println(cr / (1000 + v));
            v += 1000;
            cr = 0;
        }

    }

    public void probaE3C() {

        double cr = 0;

        int v = 0;
        for (int j = 0; j < 100; j++) {
            for (int i = 0; i < 1000 + v; i++) {
                this.paquet = new Paquet(Couleur.values(), 3, Figure.values(), Texture.values());

                this.paquet.melanger();
                this.table = new Table(3, 3);
                this.table.ajoutCarte(this.paquet.piocher(this.table.getTaille()));


                if (chercherE3CSurTableOrdinateur() != null) {
                    cr++;
                }
            }
            System.out.println("proba sur " + (1000 + v) + " essaiE dE avoirE unE E3CE");
            System.out.println(cr / (1000 + v));
            v += 1000;
            cr = 0;
        }
    }


}
