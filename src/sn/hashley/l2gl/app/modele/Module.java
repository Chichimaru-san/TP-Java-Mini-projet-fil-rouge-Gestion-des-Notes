package sn.hashley.l2gl.app.modele;

public class Module {
    private String code,libelle;
    double coefficient;

    public Module(String code, String libelle, double coefficient){
        if (code.isBlank() || libelle.isBlank())
            throw new IllegalArgumentException("code or libelle is blank");
        if(coefficient <= 0)
            throw new IllegalArgumentException("coefficient > 0 invalid");
        this.code = code;
        this.libelle = libelle;
        this.coefficient = coefficient;
    }

    public Module(String code, String libelle){
        this(code,libelle,1.0);
    }

    public double getCoefficient() {
        return coefficient;
    }

    @Override
    public String toString(){
        return "Module{code = " + code + " , libelle = " + libelle + " , coefficient = " + coefficient + "}";
    }

}
