package sn.hashley.l2gl.app;

import sn.hashley.l2gl.app.modele.Etudiant;
import sn.hashley.l2gl.app.modele.Module;
import sn.hashley.l2gl.app.modele.Note;

public class Main {
    public static void main(String[] args){
        System.out.println("TD2 OK - Java fonctionne");

        //etudiant
        Etudiant e1 = new Etudiant("0041","Kyle");
        Etudiant e2 = new Etudiant("0021");
        e1.afficher();
        e2.afficher();
        System.out.println(e1);

        //Module
        Module m1 = new Module("ALGO","Algorithmique",5);
        Module m2 = new Module("JAVA","Java");

        //Note
        Note n2 = new Note(e2,m2,18);
        Note n1 = new Note(e1,m1,19.75);
        System.out.println(n1);

        //bilan final
        System.out.println("BILAN TD2: Etudiants créés: " + Etudiant.getCompteur() + " Dernière note:" + Note.getDerniereNote().getValeur() + "/20 Points  (coeff): " + Note.getDerniereNote().getModule().getCoefficient());

    }
}
