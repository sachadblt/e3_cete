public class Main {

    /**
     * Action : lance une partie de jeu "E3Cète"
     */
    public static void main(String[]args) {
        Carte c1= new Carte(Couleur.JAUNE,2,Figure.losange,Texture.rayure);
        Carte c2=new Carte(Couleur.ROUGE,3,Figure.ovale,Texture.rayure);
        //System.out.println(c2.compareTo(c1));





        Paquet p = new Paquet(Couleur.values(),100,Figure.values(),Texture.values());
        System.out.println(p);

    }

}
