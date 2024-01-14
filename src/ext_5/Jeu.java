package ext_5;

import java.util.concurrent.TimeUnit;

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
    private int scoreRecup;
    private Paquet paquet;
    private Table table;
    private int tempsStock;
    private int tempsChoisi;
    private int tempsRestant=1;
    private boolean plusDeTemps=false;
    private boolean rate=false;
    private int version;
    private int tempsA;
    private int tempsB;


    /**
     * Action :
     * - Initialise le jeu "E3Cète" en initialisant le score du joueur, le paquet et la table.
     * - La table doit être remplie.
     */

    public Jeu() {
        this.score = 0;
        this.paquet = new Paquet(Couleur.values(), 3, Figure.values(), Texture.values());
        paquet.melanger();
        this.table = new Table(3, 3);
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

    public void piocherEtPlacerNouvelleCarte(int numeroDeCarte) {
        if (numeroDeCarte >= 1 && numeroDeCarte <= table.getTaille()) {
            table.ajoutPrecis(numeroDeCarte, paquet.piocher(1)[0]);
        } else {
            System.out.println("Le numéro de carte n'est pas valide.");
        }
    }

    /**
     * Action : Ré-initialise les données et variables du jeu afin de rejouer une nouvelle partie.
     */

    public void resetJeu() {
        paquet.indice = Paquet.getNombreCartesAGenerer(Couleur.values(), 3, Figure.values(), Texture.values());
        paquet.melanger();
        this.score = 0;
        this.plusDeTemps=false;
        this.rate=false;

        this.table = new Table(3, 3);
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

    public static boolean estUnE3C(Carte[] cartes) {
        if (nbFigureE3C(cartes) && couleurE3C(cartes) && textureE3C(cartes) && figureE3C(cartes)) {
            return true;
        }

        return false;
    }

    /**
     * Action : Recherche un E3C parmi les cartes disposées sur la table.
     * Résullat :
     * - Si un E3C existe, un tableau contenant les numéros de cartes (de la table) qui forment un E3C.
     * - Sinon, la valeur null.
     */

    public int[] chercherE3CSurTableOrdinateur() {
        Carte[] aTest = new Carte[3];
        int[] t = new int[3];
        for (int i = 0; i < table.getTaille(); i++) {
            for (int p = i+1; p < table.getTaille(); p++) {
                for (int v = p+1; v < table.getTaille(); v++) {
                    aTest[0] = table.getCarte(i + 1);
                    aTest[1] = table.getCarte(p + 1);
                    aTest[2] = table.getCarte(v + 1);


                    if (i != p && p != v && i != v) {
                        if (estUnE3C(aTest)) {


                            for (int j = 0; j < 3; j++) {
                                Carte c1 = aTest[j];
                                for (int k = 1; k <= this.table.getTaille(); k++) {
                                    if (c1.compareTo(this.table.getCarte(k)) == 0) {
                                        t[j] = k;
                                        k = this.table.getTaille();
                                    }

                                }

                            }
                            return t;
                        }
                    }
                }
            }
        }


        return null;
    }

    /**
     * Action : Sélectionne alétoirement trois cartes sur la table.
     * La sélection ne doit pas contenir de doublons
     * Résullat : un tableau contenant les numéros des cartes sélectionnées alétaoirement
     */

    public int[] selectionAleatoireDeCartesOrdinateur() {
        int[] carteAleatoire = new int[3];

        do {
            carteAleatoire[0] = Ut.randomMinMax(1, table.getTaille());
            carteAleatoire[1] = Ut.randomMinMax(1, table.getTaille());
            carteAleatoire[2] = Ut.randomMinMax(1, table.getTaille());
        } while (carteAleatoire[0] == carteAleatoire[1] || carteAleatoire[1] == carteAleatoire[2]);
        return carteAleatoire;
    }

    /**
     * Résullat : Vrai si la partie en cours est terminée.
     */

    public boolean partieEstTerminee() {
        if (paquet.estVide()) {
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
        long temps = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        System.out.println("\u001B[38;2;148;0;211m" + "                ******");
        System.out.println("Votre score :   * " + this.score + " *");
        System.out.println("                ******" + "\u001B[0m");
        System.out.println("Cartes restantes : "+paquet.indice);
        this.tempsRestant=this.tempsChoisi-((int)temps-this.tempsStock);
        this.tempsA=this.tempsRestant;
        System.out.println("Temps restant : "+(this.tempsRestant/60)+" min "+(this.tempsRestant%60)+" sec");
        System.out.println(table);
        System.out.println("Que voulez vous faire ?\n(1) Chercher un E3C\n(2) Changer une carte");
        int reponse1;
        do{
            reponse1=Ut.saisirEntier();
        }while(reponse1!=1&&reponse1!=2);
        if (reponse1==1) {
            int[] numeroCartesSelectionnees = table.selectionnerCartesJoueur(3);
            temps = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
            this.tempsRestant=this.tempsChoisi-((int)temps-this.tempsStock);
            if (this.tempsRestant <= 0) {
                this.scoreRecup = this.score;
                this.plusDeTemps = true;
            }
            Carte[] cartesSelectionnees = new Carte[3];
            for (int i = 0; i < 3; i++) {
                cartesSelectionnees[i] = this.table.getCarte(numeroCartesSelectionnees[i]);
            }
            table.afficherSelection(numeroCartesSelectionnees);
            if (estUnE3C(cartesSelectionnees)) {
                this.score += 3;
                System.out.println("\u001B[32m" + "Bravo ! Vous gagnez 3 points !" + "\u001B[0m");
                System.out.println("Remplacement des cartes...");
                piocherEtPlacerNouvellesCartes(numeroCartesSelectionnees);
            } else {
                if (this.version==1){
                    this.score -= 3;
                    System.out.println("\u001B[31m" + "Oh non... vous perdez 3 points..." + "\u001B[0m");
                }
                else{
                    this.scoreRecup = this.score;
                    this.rate=true;
                }
            }
        }
        else{
            int numCarte = table.SelectionnerUneSeuleCarte();
            temps = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
            this.tempsRestant=this.tempsChoisi-((int)temps-this.tempsStock);
            if (this.tempsRestant <= 0) {
                this.scoreRecup = this.score;
                this.plusDeTemps = true;
            }
            System.out.println("Remplacement de votre carte...");
            piocherEtPlacerNouvelleCarte(numCarte);
        }
    }

    /**
     * Action : Fait jouer une partie à un joueur humain.
     * A la fin, le score final du joueur est affiché.
     */

    public void jouerHumain() {
        long temps = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        this.tempsStock = (int) temps;
        while (!partieEstTerminee() && !this.plusDeTemps && !rate) {
            jouerTourHumain();
            if(this.version==2){
                this.tempsB=this.tempsRestant;
                this.tempsChoisi+=(this.tempsA-this.tempsB);
            }
        }
        if(rate){
            System.out.println("Selection incorrecte, ce n'est pas un E3C !!!");
            System.out.println("Partie finie avec un score de " + this.scoreRecup + "   👍👍👍");
        }
        else if(plusDeTemps){
            System.out.println("Le temps de reflexion a été dépassé de "+(this.tempsRestant*-1)+" sec !!!");
            System.out.println("Plus de temps !!! Partie finie avec un score de " + this.scoreRecup + "   👍👍👍");
        }
        else {
            System.out.println("Il restait "+this.tempsRestant+" sec avant que la partie s'arrête");
            System.out.println("Partie finie avec un score de " + this.score + "   👍👍👍");
        }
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
        System.out.println("Cartes restantes : "+paquet.indice);
        System.out.println(table);
        int[] numeroCartesSelectionnees = new int[3];
        Carte[] cartesSelectionnees = new Carte[3];

        if (chercherE3CSurTableOrdinateur() != null) {
            numeroCartesSelectionnees = chercherE3CSurTableOrdinateur();

            for (int i = 0; i < 3; i++) {
                cartesSelectionnees[i] = this.table.getCarte(numeroCartesSelectionnees[i]);
            }
            table.afficherSelection(numeroCartesSelectionnees);

            if (estUnE3C(cartesSelectionnees)) {
                this.score += 3;
                System.out.println("\u001B[32m" + "Bravo ! L'Ordi gagne 3 points !" + "\u001B[0m");
            }
        } else {
            numeroCartesSelectionnees = selectionAleatoireDeCartesOrdinateur();
            for (int i = 0; i < 3; i++) {
                cartesSelectionnees[i] = this.table.getCarte(numeroCartesSelectionnees[i]);
            }
            table.afficherSelection(numeroCartesSelectionnees);
            this.score -= 1;
            System.out.println("\u001B[31m" + "Oh non... l'Ordi perd 1 point..." + "\u001B[0m");
        }
        System.out.println("Remplacement des cartes...");
        piocherEtPlacerNouvellesCartes(numeroCartesSelectionnees);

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
            Ut.pause(1000);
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
        long temps = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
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
                int reponse2;
                do {
                    System.out.println("Choisissez la version que vous voulez :");
                    System.out.println("\033[38;5;9m" + "(1)" + "\u001B[0m" + " ***** Version 1");
                    System.out.println("\033[38;5;9m" + "(2)" + "\u001B[0m" + " ***** Règles pour la version 1");
                    System.out.println("\033[38;5;9m" + "(3)" + "\u001B[0m" + " ***** Version 2");
                    System.out.println("\033[38;5;9m" + "(4)" + "\u001B[0m" + " ***** Règles pour la version 2");
                    do {
                        reponse2 = Ut.saisirEntier();
                    } while (reponse2 != 1 && reponse2 != 2 && reponse2 != 3 && reponse2 != 4);
                    if (reponse2 == 1) {
                        this.version=1;
                        int reponse3;
                        System.out.println("Choisissez votre niveau de difficulté :");
                        System.out.println("\033[38;5;208m" + "(1)" + "\u001B[0m" + " ***** Facile : 15 minutes");
                        System.out.println("\033[38;5;208m" + "(2)" + "\u001B[0m" + " ***** Moyen : 10 minutes");
                        System.out.println("\033[38;5;208m" + "(3)" + "\u001B[0m" + " ***** Difficile : 5 minutes");
                        do{
                            reponse3=Ut.saisirEntier();
                        }while(reponse3 != 1 && reponse3 != 2 && reponse3 != 3);
                        if(reponse3==1){
                            this.tempsChoisi=900;
                        } else if (reponse3==2) {
                            this.tempsChoisi=600;
                        } else if (reponse3==3) {
                            this.tempsChoisi=300;
                        }

                    } else if (reponse2 == 2) {
                        System.out.println("Bienvenue dans le mode de jeu n°1 ! Préparez-vous à relever le défi en suivant ces règles passionnantes :\n" +
                                "\n" +
                                "    Choisissez votre niveau de difficulté en associant une durée de partie :\n" +
                                "        Facile : 15 minutes\n" +
                                "        Moyen : 10 minutes\n" +
                                "        Difficile : 5 minutes\n" +
                                "\n" +
                                "    Votre mission : trouver autant d'E3C que possible dans le temps imparti.\n" +
                                "\n" +
                                "    Les règles spéciales et interactions avec le joueur sont les suivantes :\n" +
                                "        • À chaque tour, vous pouvez choisir entre sélectionner un E3C ou remplacer une carte de votre choix.\n" +
                                "        • Aucune pénalité n'est infligée si vous remplacez une carte, mais elle est retirée du paquet.\n" +
                                "        • Vous gagnez toujours 3 points en trouvant un E3C, et les trois cartes correspondantes sont retirées et remplacées.\n" +
                                "        • En cas d'erreur en indiquant un E3C, vous perdez 3 points, mais les cartes restent en place, et le tour se termine.\n" +
                                "        • Si le temps imparti est dépassé à la fin d'un tour, la dernière action n'est pas prise en compte, mais votre score reste inchangé, et la partie se termine.\n" +
                                "        • Vous pouvez également mettre fin à la partie en vidant le paquet avant l'écoulement du temps.\n" +
                                "\n" +
                                "Prêt à vous lancer dans cette aventure excitante de la version 1 ? Que le meilleur joueur gagne !");
                    } else if (reponse2 == 3) {
                        this.version=2;
                        int reponse3;
                        System.out.println("Choisissez votre niveau de difficulté :");
                        System.out.println("\033[38;5;208m" + "(1)" + "\u001B[0m" + " ***** Facile : 30 secondes");
                        System.out.println("\033[38;5;208m" + "(2)" + "\u001B[0m" + " ***** Moyen : 20 secondes");
                        System.out.println("\033[38;5;208m" + "(3)" + "\u001B[0m" + " ***** Difficile : 10 secondes");
                        do{
                            reponse3=Ut.saisirEntier();
                        }while(reponse3 != 1 && reponse3 != 2 && reponse3 != 3);
                        if(reponse3==1){
                            this.tempsChoisi=30;
                        } else if (reponse3==2) {
                            this.tempsChoisi=20;
                        } else if (reponse3==3) {
                            this.tempsChoisi=10;
                        }

                    } else if (reponse2 == 4) {
                        System.out.println("Bienvenue dans le mode de jeu n°2 ! Préparez-vous à une expérience palpitante en suivant ces règles dynamiques :\n" +
                                "\n" +
                                "    Choisissez votre niveau de difficulté en associant une durée de tour en secondes :\n" +
                                "        Facile : 30 secondes\n" +
                                "        Moyen : 20 secondes\n" +
                                "        Difficile : 10 secondes\n" +
                                "\n" +
                                "    Votre mission : trouvez autant d'E3C que possible avant que le temps ne s'épuise à chaque tour.\n" +
                                "\n" +
                                "    Les règles spéciales et interactions avec le joueur sont les suivantes :\n" +
                                "        • À chaque tour, choisissez entre sélectionner un E3C ou remplacer une carte de votre choix.\n" +
                                "        • Aucune pénalité n'est infligée si vous remplacez une carte, mais elle est retirée du paquet.\n" +
                                "        • Vous gagnez toujours 3 points en trouvant un E3C, et les trois cartes correspondantes sont retirées et remplacées.\n" +
                                "        • Si vous faites une erreur en indiquant un E3C, la partie se termine immédiatement.\n" +
                                "        • Si le temps imparti pour le tour est dépassé, la dernière action n'est pas prise en compte, votre score reste inchangé, et la partie se termine.\n" +
                                "        • Vous pouvez également mettre fin à la partie en vidant le paquet avant le temps imparti.\n" +
                                "        • Au début de chaque tour, vous disposez à nouveau de x secondes pour terminer votre tour.\n" +
                                "\n" +
                                "Prêt à défier le temps dans la version 2 ? Que la vitesse et la précision soient avec vous !");
                    }
                }while(reponse2!=1&&reponse2!=3);
                System.out.println("Préparez vous au lancement de la partie...");
                //Ut.pause(1000);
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
                System.out.println("L objectif est de realiser des ensembles de trois Cartes, notes E3C. Un ensemble de trois Cartes est un E3C si et seulement si : ");
                System.out.println("Pour chaque caracteristique, l’ensemble des trois Cartes doivent etre toutes egales ou toutes differentes");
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
