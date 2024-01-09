/**
 * La classe Paquet représente un paquet de cartes.
 * Les cartes sont stockées dans un tableau fixe et un indice (entier) permet de connaître le nombre de cartes
 * restantes (non piochées) dans le paquet. Quand on pioche, cet indice diminue.
 * Dans les traitements, on considère alors seulement les cartes se trouvant entre 0 et cet indice (exclus).
 * Par conséquent, on ne supprime pas vraiment les cartes piochées, on les ignore juste.
 * On a donc besoin de connaître :
 * - Le tableau stockant les cartes.
 * - Le nombre de cartes restantes dans le paquet.
 */
public class Paquet {

    private Carte[] cartes ;
    public int indice;

    /**
     * Pre-requis : figures.length > 0, couleurs.length > 0, textures.length > 0, nbFiguresMax > 0
     * <p>
     * Action : Construit un paquet de cartes mélangé contenant toutes les cartes incluant 1 à nbFiguresMax figures
     * qu'il est possibles de créer en combinant les différentes figures, couleurs et textures précisées en paramètre.
     * Bien sûr, il n'y a pas de doublons.
     * <p>
     * Exemple :
     * - couleurs = [Rouge, Jaune]
     * - nbFiguresMax = 2
     * - figures = [A, B]
     * - textures = [S, T]
     * Génère un paquet (mélangé) avec toutes les combinaisons de cartes possibles pour ces caractéristiques : 1-A-S (rouge), 1-A-T (rouge), etc...
     */

    public Paquet(Couleur[] couleurs, int nbFiguresMax, Figure[] figures, Texture[] textures) {
            cartes=new Carte[getNombreCartesAGenerer(couleurs,nbFiguresMax,figures,textures)];
            for (int coul=0;coul<couleurs.length;coul++){
                for (int nbFig=0;nbFig<nbFiguresMax;nbFig++){
                    for (int fig=0;fig<figures.length;fig++){
                        for (int text=0;text<textures.length;text++){
                            this.cartes[this.indice] = new Carte(couleurs[coul],nbFig,figures[fig],textures[text]);
                            this.indice++;
                        }
                    }
                }
            }
            //melanger();
    }

    /**
     * Action : Construit un paquet par recopie en copiant les données du paquet passé en paramètre.
     */

    public Paquet(Paquet paquet) {
        this.cartes = new Carte[paquet.indice];

        for (int i = 0; i < paquet.indice; i++) {
            this.cartes[i] = new Carte(
                    paquet.cartes[i].getCouleur(),
                    paquet.cartes[i].getNbFigures(),
                    paquet.cartes[i].getFigure(),
                    paquet.cartes[i].getTexture()
            );
        }

        this.indice = paquet.indice;
    }


    /**
     * Pre-requis : figures.length > 0, couleurs.length > 0, textures.length > 0, nbFiguresMax > 0
     * <p>
     * Resultat : Le nombre de cartes uniques contenant entre 1 et nbFiguresMax figures qu'il est possible de générer en
     * combinant les différentes figures, couleurs et textures précisées en paramètre.
     */

    public static int getNombreCartesAGenerer(Couleur[] couleurs, int nbFiguresMax, Figure[] figures, Texture[] textures) {
        return (couleurs.length*nbFiguresMax*figures.length* textures.length);
    }

    /**
     * Action : Mélange aléatoirement les cartes restantes dans le paquet.
     * Attention, on rappelle que le paquet peut aussi contenir des cartes déjà piochées qu'il faut ignorer.
     */

    public void melanger() {
        for (int i=0;i<10000;i++){
            int carte1 = Ut.randomMinMax(0,this.indice-1);
            int carte2 = Ut.randomMinMax(0,this.indice-1);
            Carte c1 = this.cartes[carte1];
            this.cartes[carte1]=this.cartes[carte2];
            this.cartes[carte2]= c1;
        }
    }

    /**
     * Action : Calcule et renvoie un paquet trié à partir du paquet courant (this) selon la méthode du tri selection.
     * Le tri est effectué à partir des données du paquet courant (this) mais celui-ci ne doit pas être modifié !
     * Une nouvelle instance du paquet est traitée et renvoyée.
     * On rappelle que le paquet peut aussi contenir des cartes déjà piochées  qu'il faut ignorer (voir partie 2 de la SAE).
     * Le tri doit fonctionner que le Paquet soit plein ou non.
     * https://www.youtube.com/watch?v=Ns4TPTC8whw&t=2s vidéo explicative
     */


    public Paquet trierSelection() {
        int taillePaquet = this.indice;
        //int compte=1;

        for (int i = 0; i < taillePaquet - 1; i++) {
            //compte++;
            int indiceMin = i;
            for (int j = i + 1; j < taillePaquet; j++) {
                //compte++;
                if (this.cartes[j].compareTo(this.cartes[indiceMin]) < 0) {
                    indiceMin = j;
                    //compte++;
                }
            }
            Carte c1 = new Carte(this.cartes[i].getCouleur(), this.cartes[i].getNbFigures(),
                    this.cartes[i].getFigure(), this.cartes[i].getTexture());
            //compte++;
            this.cartes[i] = new Carte(this.cartes[indiceMin].getCouleur(), this.cartes[indiceMin].getNbFigures(),
                    this.cartes[indiceMin].getFigure(), this.cartes[indiceMin].getTexture());
            //compte++;
            this.cartes[indiceMin] = c1;
            //compte++;
        }
        //System.out.println("actions selection : "+compte);

        return this;
    }




    /**
     * Action : Calcule et renvoie un paquet trié à partir du paquet courant (this) selon la méthode du tri bulles.
     * Le tri est effectué à partir des données du paquet courant (this) mais celui-ci ne doit pas être modifié !
     * Une nouvelle instance du paquet est traitée et renvoyée.
     * On rappelle que le paquet peut aussi contenir des cartes déjà piochées  qu'il faut ignorer (voir partie 2 de la SAE).
     * Le tri doit fonctionner que le Paquet soit plein ou non.
     * https://www.youtube.com/watch?v=lyZQPjUT5B4&embeds_referring_euri=https%3A%2F%2Fwww.developpez.com%2F&source_ve_path=Mjg2NjY&feature=emb_logo
     * vidéo explicative
     */

    public Paquet trierBulles() {
        int taillePaquet = this.indice;
        //int compte=1;

        for (int i = 0; i < taillePaquet - 1; i++) {
            //compte++;
            for (int j = 0; j < taillePaquet - i - 1; j++) {
                //compte++;
                if (this.cartes[j].compareTo(this.cartes[j + 1]) > 0) {
                    Carte c1 = new Carte(this.cartes[j].getCouleur(), this.cartes[j].getNbFigures(),
                            this.cartes[j].getFigure(), this.cartes[j].getTexture());
                    //compte++;
                    this.cartes[j] = new Carte(this.cartes[j + 1].getCouleur(), this.cartes[j + 1].getNbFigures(),
                            this.cartes[j + 1].getFigure(), this.cartes[j + 1].getTexture());
                    //compte++;
                    this.cartes[j + 1] = c1;
                    //compte++;
                }
            }
        }
        //System.out.println("actions bulles : "+compte);
        return this;
    }

    /**
     * Action : Calcule et renvoie un paquet trié à partir du paquet courant (this) selon la méthode du tri insertion.
     * Le tri est effectué à partir des données du paquet courant (this) mais celui-ci ne doit pas être modifié !
     * Une nouvelle instance du paquet est traitée et renvoyée.
     * On rappelle que le paquet peut aussi contenir des cartes déjà piochées  qu'il faut ignorer (voir partie 2 de la SAE).
     * Le tri doit fonctionner que le Paquet soit plein ou non.
     * https://www.youtube.com/watch?v=ROalU379l3U&t=1s : vidéo explicative
     */

    public Paquet trierInsertion() {
        int taillePaquet = this.indice;
        //int compte=1;

        for (int i = 1; i < taillePaquet; ++i) {
            //compte++;
            Carte c1 = this.cartes[i];
            //compte++;
            int j = i - 1;
            //compte++;
            while (j >= 0 && this.cartes[j].compareTo(c1) > 0) {
                this.cartes[j + 1] = this.cartes[j];
                //compte++;
                j = j - 1;
                //compte++;
            }
            this.cartes[j + 1] = c1;
            //compte++;
        }
        //System.out.println("actions insertion : "+compte);
        return this;
    }

    /**
     * Action : Permet de tester les différents tris.
     * On doit s'assurer que chaque tri permette effectivement de trier un paquet mélangé.
     * Des messages d'informations devront être affichés.
     * La méthode est "static" et ne s'effectue donc pas sur la paquet courant "this".
     */

    public static void testTris(){
        Paquet paquet = new Paquet(Couleur.values(), 3, Figure.values(), Texture.values());
        System.out.println(getNombreCartesAGenerer(Couleur.values(), 3, Figure.values(), Texture.values()));
        paquet.melanger();

        System.out.println("Paquet avant le tri par selection :");
        System.out.println(paquet);
        paquet.trierSelection();
        System.out.println("Paquet après le tri par selection -------------------------------");
        System.out.println(paquet);
        paquet.melanger();

        System.out.println("Paquet avant le tri à bulles :");
        System.out.println(paquet);
        paquet.trierBulles();
        System.out.println("Paquet après le tri à bulles --------------------------------------");
        System.out.println(paquet);
        paquet.melanger();

        System.out.println("Paquet avant le tri par insertion :");
        System.out.println(paquet);
        paquet.trierInsertion();
        System.out.println("Paquet après le tri par insertion ----------------------------------");
        System.out.println(paquet);

    }
    public static void testTestTris() {
        long moyselection=0;
        long moybulle=0;
        long moyintersection=0;
        for (int i=1;i<2000;i+=100){
            Paquet paquet = new Paquet(Couleur.values(), i, Figure.values(), Texture.values());
            System.out.println(getNombreCartesAGenerer(Couleur.values(), i, Figure.values(), Texture.values()));

            paquet.melanger();
            System.out.println("temps trie selection ");
            long tempsExec = Ut.getTempsExecution(paquet::trierSelection);
            moyselection+=tempsExec;
            System.out.println(tempsExec);


            paquet.melanger();
            System.out.println("temps trie bulles ");
            long tempsExecbu = Ut.getTempsExecution(paquet::trierBulles);
            moybulle+=tempsExecbu;
            System.out.println(tempsExecbu);


            paquet.melanger();
            System.out.println("temps trie intersection ");
            long tempsExecin = Ut.getTempsExecution(paquet::trierInsertion);
            moyintersection+=tempsExecin;
            System.out.println(tempsExecin);
            System.out.println();
            System.out.println();

        }

        System.out.println("Moyenne temps trie selection : " + moyselection / 50);
        System.out.println("Moyenne temps trie bulles : " + moybulle / 50);
        System.out.println("Moyenne temps trie insertion : " + moyintersection / 50);
    }

    /**
     * Pre-requis : 0 < nbCartes <= nombre de cartes restantes dans le paquet.
     * <p>
     * Action : Pioche nbCartes Cartes au dessus du Paquet this (et met à jour son état).
     * <p>
     * Résultat : Un tableau contenant les nbCartes Cartes piochees dans le Paquet.
     * <p>
     * Exemple :
     * Contenu paquet : [A,B,C,D,E,F,G]
     * Nombre de cartes restantes : 5. On considère donc seulement les cartes de 0 à 4.
     * <p>
     * piocher(3)
     * Contenu paquet : [A,B,C,D,E,F,G]
     * Nombre de cartes restantes : 2
     * Renvoie [E,D,C]
     */

    public Carte[] piocher(int nbCartes) {
        Carte[] cartesPiochees = new Carte[nbCartes];
        if (peutPicoher(nbCartes)){
            for (int i = 0; i < nbCartes; i++) {
                cartesPiochees[i] = this.cartes[this.indice-i-1];
            }
            this.indice -= nbCartes;
        }
        return cartesPiochees;
    }

    /**
     * Résultat : Vrai s'il reste assez de cartes dans le paquet pour piocher nbCartes.
     */

    public boolean peutPicoher(int nbCartes) {
        return nbCartes > 0 && nbCartes <= this.indice;
    }

    /**
     * Résultat : Vrai s'il ne reste plus aucune cartes dans le paquet.
     */

    public boolean estVide() {
        return this.indice == 0;
    }

    /**
     * Résultat : Une chaîne de caractères représentant le paquet sous la forme d'un tableau
     * [X, Y, Z...] représentant les cartes restantes dans le paquet.
     * <p>
     * Exemple :
     * Contenu paquet : 1-O-P (rouge), 2-C-V (jaune), 3-L-P (jaune), 3-L-P (rouge), 1-L-V (bleu)
     * Nombre de cartes restantes : 3
     * Retourne [1-O-P, 2-C-V, 3-L-P] (et chaque représentation d'une carte est coloré selon la couleur de la carte...)
     */

    @Override
    public String toString() {
        String str ="";
        for (int i=0;i<this.indice;i++){
            str+=this.cartes[i].toString()+"\n";
        }
        return str;
    }
}
