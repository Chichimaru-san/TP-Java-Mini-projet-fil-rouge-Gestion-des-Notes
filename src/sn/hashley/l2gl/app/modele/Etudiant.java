package sn.hashley.l2gl.app.modele;

public class Etudiant {
    private static int compteur = 0;

    private String matricule;
    private String nom;

    public Etudiant(String matricule,String nom){
        if(matricule.isEmpty() || nom.isEmpty() || matricule.isBlank() || nom.isBlank())
            throw new IllegalArgumentException("Matricule or nom empty or blank");
        this.matricule = matricule;
        this.nom = nom;
        ++compteur;
    }

    public Etudiant(String matricule){
        this(matricule,"Inconnu");
        ++compteur;
    }

    public String getMatricule(){
        return matricule;
    }
    public String getNom(){
        return nom;
    }

    public static int getCompteur(){
        return compteur;
    }

    public void setNom(String nom) {
        if(nom.isBlank() || nom.isEmpty())
            throw new IllegalArgumentException("nom blank or empty");
        this.nom = nom;
    }

    public void afficher(){
        System.out.println(matricule + '-' + nom);
    }


    @Override
    public String toString(){
        return "Etudiant{matricule = " + matricule + " , nom = " + nom + "}";
    }
}
