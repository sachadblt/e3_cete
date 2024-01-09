package ext1;

public class Main {

    /**
     * Action : lance une partie de jeu "E3Cète"
     */
    public static void main(String[]args) {

        //base.Paquet.testTris();
        /*Paquet p1 = new Paquet(Couleur.values(),1, Figure.values(), Texture.values());
        p1.melanger();
        System.out.println("p1"+p1);
        Paquet p2 = new Paquet(p1);
        System.out.println("p2"+p2);
        p2.melanger();
        System.out.println("p1"+p1);
        System.out.println("p2"+p2);

         */
        base.Jeu jeu = new base.Jeu();
        jeu.jouer();
        //jeu.probaE3C();
        //Paquet.testTris();

        /*
        base.Carte c1= new base.Carte(base.Couleur.JAUNE,2,base.Figure.losange,base.Texture.rayure);
        base.Carte c2=new base.Carte(base.Couleur.ROUGE,3,base.Figure.rectangle,base.Texture.pleine);
        //System.out.println(c2.compareTo(c1));
        String str = "2,3";
        base.Coordonnees coo= new base.Coordonnees(1,3);
        base.Paquet.testTris();

        //base.Jeu jeu = new base.Jeu();
        //jeu.jouer();
        base.Paquet paquet = new base.Paquet(base.Couleur.values(),3,base.Figure.values(),base.Texture.values());



        //System.out.println((Arrays.toString(jeu.chercherE3CSurTableOrdinateur())));
        /*
        base.Table t = new base.Table(3,3);
        System.out.println(t);
        t.carteExiste(coo);
        System.out.println(coo);
        */
    }


}
