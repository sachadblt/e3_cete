package ext_1_2_3_4;

public class Coordonnees {


    /**
     * La classe base.Coordonnees représente les coordonnées (i,j) d'une base.Carte sur la base.Table
     * ou i représenta la ligne et j la colonne
     * Cette classe est utilisée uniquement pour intéragir avec l'utilisateur
     */
    private String i;
    private int j;


    /**
     * Pre-requis : x,y>=0
     * Action : Construit des Coordonnées ayant x comme numéro de ligne et y comme numéro de colonne
     */
    public Coordonnees(String x, int y) {
        this.i = x;
        this.j = y;
    }

    /**
     * Pre-requis : input est sous la forme  suivante : int,int
     * Action : Construit des Coordonnées ayant x comme numéro de ligne et y comme numéro de colonne
     */
    public Coordonnees(String input) {
        String[] splited = input.split(",");
        //splitted est un tableau de String qui contient les sous chaines de caracteres contenues dans input et séparées par ','

        if (formatEstValide(input)) {
            this.i = splited[0];
            this.j = Integer.parseInt(splited[1]);
        }


    }

    /**
     * Action : Retourne le numéro de la ligne
     */
    public int getLigne() {
        if (this.i==null){
            return -1;
        }
        for (int i=0;i<Alphabet.values().length;i++){
            if (this.i.equals(Alphabet.values()[i].getAbreviation())){
                return i+1;
            };
        }
        return -1;
    }

    /**
     * Action : Retourne le numéro de la colonne
     */
    public int getColonne() {
        return this.j;
    }

    /**
     * Pre-requis : aucun
     * Action : Retourne vrai si la variable input est dans un format valide à savoir int,int
     * Aide : On peut utiliser base.Ut.estNombre pour vérifier qu'une chaîne de caractères est bien un nombre.
     */
/*    public static boolean formatEstValide(String input) {
        boolean estNombre = true;
        String[] splited = input.split(",");
        //splitted est un tableau de String qui contient les sous chaines de caracteres contenues dans input et séparées par ','
        if (splited.length != 2) {
            System.out.println("Format non valide, saisissez une nouvelle carte");
            return false;
        }
        for (int i = 0; i < 2; i++) {
            estNombre = Ut.estNombre(splited[i]);
            if (!estNombre) {
                return estNombre;
            }

        }

        return estNombre;
    }
*/

    private static boolean estDansAlphabet(String str) {
        for (int i = 0; i< ext_1_2_3_4.Alphabet.values().length; i++) {
            if (ext_1_2_3_4.Alphabet.values()[i].getAbreviation().equals(str)) {
                return true;
            }
        }
        return false;
    }


    public static boolean formatEstValide(String input) {
        boolean estNombre = true;
        String[] splited = input.split(",");
        //splitted est un tableau de String qui contient les sous chaines de caracteres contenues dans input et séparées par ','
        if (splited.length != 2) {
            System.out.println("Format non valide, saisissez une nouvelle carte");
            return false;
        }

        if (!base.Ut.estNombre(splited[1]) || !estDansAlphabet(splited[0])) {
            return false;
        }


        return estNombre;
    }


}
