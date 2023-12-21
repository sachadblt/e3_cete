public class Main {

    /**
     * Action : lance une partie de jeu "E3Cète"
     */
    public static void main(String[]args) {
        //System.out.println(new Carte(Couleur.jaune,2,Figure.losange,Texture.rayure));
        Paquet p1 = new Paquet(Couleur.values(),3,Figure.values(),Texture.values());
        System.out.println(p1);
    }

}
