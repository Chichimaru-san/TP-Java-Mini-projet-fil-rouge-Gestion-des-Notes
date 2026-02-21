package sn.hashley.l2gl.app.modele;

public class Note {
    private static Note derniereNote;
    private Etudiant etudiant;

    private Module module;

    private double valeur;

    public Note(Etudiant e, Module m, double valeur){
        if(e == null)
            throw new IllegalArgumentException("e is null");
        if(m == null)
            throw new IllegalArgumentException("m is null");
        if(valeur >20 || valeur < 0)
            throw new IllegalArgumentException("valeur invalid");

        this.etudiant = e;
        this.module = m;
        this.valeur = valeur;
        derniereNote = this;
    }

    public static Note getDerniereNote(){
        return derniereNote;
    }
    public Etudiant getEtudiant() {

        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        if(valeur >20 || valeur < 0)
            throw new IllegalArgumentException("valeur invalid");
        this.valeur = valeur;
    }

    public double point(){
        return valeur * module.getCoefficient();
    }

    @Override
    public String toString(){
        return "Note{etudiant = " + etudiant + " , module = " + module + " , valeur = " + valeur + "}";
    }
}
