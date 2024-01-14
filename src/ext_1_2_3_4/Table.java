package ext_1_2_3_4;

/**
 * La classe base.Table représente une table de jeu contenant des cartes.
 * <p>
 * La table est représentée graphiquement par une matrice.
 * On peut donc avoir des tables de dimensions 3x3, 3x4, 4x4, 5x5, 10x15...
 * En mémoire, la base.Table est représentée par un simple tableau (à une dimension)
 * Quand elle est initialisée, la table est vide.
 * <p>
 * Pour désigner une carte sur la table, on utilise des coordonées (i,j) ou i représenta la ligne et j la colonne.
 * Les lignes et colonnes sont numérotés à partir de 1.
 * Les cartes sont numérotées à partir de 1.
 * <p>
 * Par exemple, sur une table 3x3, la carte en position (1,1) est la premiere carte du tableau, soit celle à l'indice 0.
 * La carte (2,1) => carte numéro 4 stockée à l'indice 3  dans le tableau représenatnt la table
 * La carte (3,3) => carte numéro 9 stockée à l'indice 8  dans le tableau représenatnt la table
 */
public class Table {
    private Carte[] table;
    private int largeur;
    private int hauteur;

    /**
     * Pre-requis : hauteur >=3, largeur >=3
     * <p>
     * Action : Construit une table "vide" avec les dimensions précisées en paramètre.
     * <p>
     * Exemple : hauteur : 3, largeur : 3 => construit une table 3x3 (pouvant donc accueillir 9 cartes).
     */

    public Table(int hauteur, int largeur) {
        this.table = new Carte[hauteur * largeur];
        this.hauteur = hauteur;
        this.largeur = largeur;

    }

    /**
     * Résullat : Le nombre de cartes que la table peut stocker.
     */

    public int getTaille() {
        return this.table.length;
    }

    /**
     * Pre-requis : la table est pleine
     * Action : Affiche des cartes de la table sous forme de matrice
     * L'affichage des cartes doit respecter le format défini dans la classe base.Carte (chaque carte doit donc être colorée).
     * On ne donne volontairement pas d'exemple puisque celà depend du choix fait pour votre représentation de base.Carte
     */

    public String toString() {
        int ligne=0;
        System.out.println();
        String table = "";
        String numLigne="    ";
        for (int j=1;j<=this.largeur;j++){
            numLigne+=j +"      ";
        }
        System.out.println(numLigne);
        for (int i = 0; i < this.hauteur*this.largeur; i++) {
            if ((i+1)%this.largeur==1){
                table+=Alphabet.values()[ligne].getAbreviation()+" ";
                ligne++;}
            if (this.table[i]==null){
                table = table +" VIDE  ";
            }
            else if (this.table[i]!=null) {
                table = table + this.table[i] + "  ";
            }
            if ((i+1)%this.largeur==0){
                table += "\n";
            }
        }


        return table;
    }

    /**
     * Résultat : Vrai si la carte située aux coordonnées précisées en paramètre est une carte possible pour la table.
     */
    public boolean carteExiste(Coordonnees coordonnees) {
        if (coordonnees.getLigne() <= 0 || coordonnees.getColonne() <= 0 || coordonnees.getLigne() > this.hauteur || coordonnees.getColonne() > this.largeur) {
            System.out.println("la carte n'existe pas");
            return false;
        }

        return true;
    }

    /**
     * Pre-requis :
     * Il reste des cartes sur la table.
     * <p>
     * Action : Fait sélectionner au joueur (par saisie de ses coordonnées) une carte valide (existante) de la table.
     * L'algorithme doit faire recommencer la saisie au joueur s'il ne saisit pas une carte valide.
     * <p>
     * Résullat : Le numéro de carte sélectionné.
     */

    public int faireSelectionneUneCarte() {
        Coordonnees coo;
        do {
            System.out.println("Sélectionnez une carte avec les coordonnées (ligne, colonne): ");
            coo = new Coordonnees(Ut.saisirChaine());
        } while (!carteExiste(coo) || getCarte((coo.getLigne() - 1) * this.largeur + (coo.getColonne() - 1)) == null);

        return (coo.getLigne() - 1) * this.largeur + (coo.getColonne() - 1) + 1;
    }
    // La carte (2,1) => carte numéro 4 stockée à l'indice 3  dans le tableau représenatnt la table


    /**
     * Pre-requis : 1<=nbCartes <= nombre de Cartes de this
     * Action : Fait sélectionner nbCartes Cartes au joueur  sur la table en le faisant recommencer jusqu'à avoir une sélection valide.
     * Il ne doit pas y avoir de doublons dans les numéros de cartes sélectionnées.
     * Résullat : Un tableau contenant les numéros de cartes sélectionnées.
     */

    public int[] selectionnerCartesJoueur(int nbCartes) {
        int[] lesCarte = new int[nbCartes];
        boolean b;
        int carte;
        for (int i = 0; i < nbCartes; i++) {

            do {
                b=false;
                carte = faireSelectionneUneCarte();
                for (int a=0;a<i;a++){
                    if (lesCarte[a]==carte){
                        b=true;
                        System.out.println("Veuillez renseigner une case différente");
                    }
                }
            }while (b);
            lesCarte[i] = carte;

        }
        return lesCarte;
    }

    /**
     * Action : Affiche les cartes de la table correspondantes aux numéros de cartes contenus dans selection
     * Exemple de format d'affichage : "Sélection : 2-O-H 3-O-H 2-C-H"
     * Les cartes doivent être affichées "colorées"
     */

    public void afficherSelection(int[] selection) {
        String carteSelect = "Selection : ";
        for (int i = 0; i < selection.length; i++) {
            Carte carteCourante = table[selection[i] - 1];
            if (carteCourante != null) {
                carteSelect = carteSelect + carteCourante.getCouleur().getAbreviation() +
                        carteCourante.getNbFigures() + "-" + carteCourante.getFigure().getAbreviation() +
                        "-" + carteCourante.getTexture().getAbreviation() + " ";
            } else {
                carteSelect += "VIDE ";
            }
        }
        System.out.println(carteSelect);
    }

    public void ajoutCarte(Carte[] ajout){
        for (int i=0;i< ajout.length;i++){
            table[i]=ajout[i];
        }
    }
    public void ajoutPrecis(int numCarte, Carte carte){
        table[numCarte-1]=carte;
    }

    public void ajoutNull(int numCarte){
        table[numCarte-1]=null;
    }
    public Carte uneCarte() {
       return table[Ut.randomMinMax(0, 8)];
    }

    public Carte getCarte(int a){
        return table[a-1];
    }

    public Carte uneCarteAleatoire() {
        int indiceCarte;
        do {
            indiceCarte = Ut.randomMinMax(0, table.length - 1);
        } while (table[indiceCarte] == null);

        return table[indiceCarte];
    }

    public int indexCarte(Carte carte) {
        for (int i = 0; i < table.length; i++) {
            if (table[i] != null && table[i] == carte) {
                return i;
            }
        }
        return -1;  // Retourne -1 si la carte n'est pas trouvée
    }
    public int indexCarteAleatoire() {
        int index;
        do {
            index = Ut.randomMinMax(0, table.length - 1);
        } while (table[index] == null);

        return index;
    }


}
