package ext1et2;

import java.util.ArrayList;

import java.util.Arrays;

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
    private boolean vide = false;
    private boolean videFin = false;


    /**
     * Action :
     * - Initialise le jeu "E3Cète" en initialisant le score du joueur, le paquet et la table.
     * - La table doit être remplie.
     */

    public Jeu() {
        do {
            System.out.println("Hauteur de la table (minimun 3) :");
            hauteur = Ut.saisirEntier();
        } while (hauteur < 3);
        do {
            System.out.println("Largeur de la table (minimun 3) :");
            largeur = Ut.saisirEntier();
        } while (largeur < 3);
        do {
            System.out.println("des ensembles de combien de carte voulez vous faire?");
            this.xc = Ut.saisirEntier();
        } while (this.xc < 1 || this.xc >= 20 || this.xc > (this.largeur * this.hauteur));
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
        System.out.println("des ensembles de combien de carte voulez vous faire?");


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
        /*int compteE3C = 0;

        if ((cartes[0].getCouleur() == cartes[1].getCouleur() && cartes[1].getCouleur() == cartes[2].getCouleur()) || (cartes[0].getCouleur() != cartes[1].getCouleur() && cartes[1].getCouleur() != cartes[2].getCouleur() && cartes[0].getCouleur() != cartes[2].getCouleur())) {
            compteE3C++;
        }
        if ((cartes[0].getTexture() == cartes[1].getTexture() && cartes[1].getTexture() == cartes[2].getTexture()) || (cartes[0].getTexture() != cartes[1].getTexture() && cartes[1].getTexture() != cartes[2].getTexture() && cartes[0].getTexture() != cartes[2].getTexture())) {
            compteE3C++;
        }
        if ((cartes[0].getFigure() == cartes[1].getFigure() && cartes[1].getFigure() == cartes[2].getFigure()) || (cartes[0].getFigure() != cartes[1].getFigure() && cartes[1].getFigure() != cartes[2].getFigure() && cartes[0].getFigure() != cartes[2].getFigure())) {
            compteE3C++;
        }
        if ((cartes[0].getNbFigures() == cartes[1].getNbFigures() && cartes[1].getNbFigures() == cartes[2].getNbFigures()) || (cartes[0].getNbFigures() != cartes[1].getNbFigures() && cartes[1].getNbFigures() != cartes[2].getNbFigures() && cartes[0].getNbFigures() != cartes[2].getNbFigures())) {
            compteE3C++;
        }*/

        return nbFigureE3C(cartes) && couleurE3C(cartes) && textureE3C(cartes) && figureE3C(cartes);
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
                for (int v = p + 1; v < table.getTaille(); v++) {
                    for (int x = v + 1; x < table.getTaille(); x++) {
                        aTest[0] = table.getCarte(i + 1);
                        aTest[1] = table.getCarte(p + 1);
                        aTest[2] = table.getCarte(v + 1);
                        aTest[3] = table.getCarte(x + 1);

                        if (!tabContientNull(aTest)) {
                            if (i != p && p != v && i != v && x != p && x != i && x != v) {
                                if (estUnExC(aTest)) {

                                    for (int j = 0; j < this.xc; j++) {
                                        Carte c1 = aTest[j];
                                        for (int k = 1; k <= this.table.getTaille(); k++) {
                                            if (this.table.getCarte(k) != null) {
                                                if (c1.compareTo(this.table.getCarte(k)) == 0) {
                                                    t[j] = k;
                                                    k = this.table.getTaille();
                                                }
                                            }

                                        }

                                    }
                                    return t;
                                }
                            }
                        }
                    }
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

    public Carte[] tableSansNul(Carte[] tab) {
        int compte = 0;
        if (tabContientNull(tab)) {
            for (int i = 0; i < tab.length; i++) {
                if (tab[i] == null) {
                    compte++;
                }
            }
            Carte[] nouvTab = new Carte[tab.length - compte];
            int compteNouv = 0;
            for (int i = 0; i < tab.length; i++) {
                if (tab[i] != null) {
                    nouvTab[compteNouv] = tab[i];
                    compteNouv++;
                }
            }
            return nouvTab;
        }
        return tab;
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
        this.vide = false;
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
                //System.out.println("Cartes restantes : " + paquet.indice);
            }
            if (paquet.indice == 0) {
                System.out.println("Remplacement des cartes...");
                piocherEtPlacerNull(numeroCartesSelectionnees);
                this.vide = !this.vide;
            }

        } else {
            numeroCartesSelectionnees = selectionAleatoireDeCartesOrdinateur();
            for (int i = 0; i < this.xc; i++) {
                cartesSelectionnees[i] = this.table.getCarte(numeroCartesSelectionnees[i]);
            }
            table.afficherSelection(numeroCartesSelectionnees);
            this.score -= this.xc / 3;
            System.out.println("\u001B[31m" + "Oh non... l'Ordi perd " + this.xc / 3 + " point..." + "\u001B[0m");
            //System.out.println("Cartes restantes : " + paquet.indice);
        }
        if (paquet.indice != 0) {
            System.out.println("Remplacement des cartes...");
            piocherEtPlacerNouvellesCartes(numeroCartesSelectionnees);
        }
        if (paquet.indice == 0 && chercherE3CSurTableOrdinateur() == null) {
            this.videFin = !this.videFin;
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
        }/*
        if (paquet.indice == 0 && chercherE3CSurTableOrdinateur() == null) {
            this.videFin = !this.videFin;
        }
        if (paquet.indice == 0) {

            while (this.vide || !this.videFin) {
                Ut.pause(1000);
                joueurTourOrdinateur();
            }
        }*/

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
