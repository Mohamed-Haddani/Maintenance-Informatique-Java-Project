package model;

public class Machine {
    private Integer id;
    private String reference;
    private String type;
    private String etat;

    public Machine() {}
    public Machine(Integer id, String reference, String type, String etat) {
        this.id = id;
        this.reference = reference;
        this.type = type;
        this.etat = etat;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }
    @Override public String toString() { return reference + " (" + type + ")"; }

}
