import java.util.Arrays;

public class Main {

    /**
     * Action : lance une partie de jeu "E3Cète"
     */
    public static void main(String[]args) {

        //Paquet.testTris();
        Paquet p1 = new Paquet(Couleur.values(),1,Figure.values(),Texture.values());
        p1.melanger();
        System.out.println("p1"+p1);
        Paquet p2 = new Paquet(p1);
        System.out.println("p2"+p2);
        p2.melanger();
        System.out.println("p1"+p1);
        System.out.println("p2"+p2);

        //Jeu jeu = new Jeu();
        //jeu.jouer();
        //jeu.probaE3C();

        /*
        Carte c1= new Carte(Couleur.JAUNE,2,Figure.losange,Texture.rayure);
        Carte c2=new Carte(Couleur.ROUGE,3,Figure.rectangle,Texture.pleine);
        //System.out.println(c2.compareTo(c1));
        String str = "2,3";
        Coordonnees coo= new Coordonnees(1,3);
        Paquet.testTris();

        //Jeu jeu = new Jeu();
        //jeu.jouer();
        Paquet paquet = new Paquet(Couleur.values(),3,Figure.values(),Texture.values());



        //System.out.println((Arrays.toString(jeu.chercherE3CSurTableOrdinateur())));
        /*
        Table t = new Table(3,3);
        System.out.println(t);
        t.carteExiste(coo);
        System.out.println(coo);
        */
    }


}
