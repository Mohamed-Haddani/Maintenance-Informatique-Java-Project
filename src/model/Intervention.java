package model;

import java.sql.Date;

public class Intervention {

    private Integer id;
    private Machine machine;
    private Technicien technicien;
    private Date dateIntervention;
    private int dureeMinutes;
    private String type;

    public Intervention() {
    }

    public Intervention(Integer id, Machine machine, Technicien technicien,
                        Date dateIntervention, int dureeMinutes, String type) {
        this.id = id;
        this.machine = machine;
        this.technicien = technicien;
        this.dateIntervention = dateIntervention;
        this.dureeMinutes = dureeMinutes;
        this.type = type;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Machine getMachine() {
        return machine;
    }

    public void setMachine(Machine machine) {
        this.machine = machine;
    }

    public Technicien getTechnicien() {
        return technicien;
    }

    public void setTechnicien(Technicien technicien) {
        this.technicien = technicien;
    }

    public Date getDateIntervention() {
        return dateIntervention;
    }

    public void setDateIntervention(Date dateIntervention) {
        this.dateIntervention = dateIntervention;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public void setDureeMinutes(int dureeMinutes) {
        this.dureeMinutes = dureeMinutes;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
