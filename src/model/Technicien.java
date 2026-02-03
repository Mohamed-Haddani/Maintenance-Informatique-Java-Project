package model;

public class Technicien {
    private Integer id;
    private String nom;
    private String specialite;
    private String email;

    public Technicien() {}
    public Technicien(Integer id, String nom, String specialite, String email) {
        this.id = id;
        this.nom = nom;
        this.specialite = specialite;
        this.email = email;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override public String toString() { return nom + " (" + specialite + ")"; }
}
