/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import java.sql.Date;

/**
 *
 * @author Iheb
 */
public class Communaute {
    private int Id;
    private String Nom;
    private String Description;
    private String Type;
    private String Location;
    private Date Date;

    public Communaute() {
    }

    public Communaute(int Id, String Nom, String Description, String Type, String Location, Date Date) {
        this.Id = Id;
        this.Nom = Nom;
        this.Description = Description;
        this.Type = Type;
        this.Location = Location;
        this.Date = Date;
    }

    public Communaute(String Nom, String Description, String Type, String Location, Date Date) {
        this.Nom = Nom;
        this.Description = Description;
        this.Type = Type;
        this.Location = Location;
        this.Date = Date;
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String Nom) {
        this.Nom = Nom;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String Location) {
        this.Location = Location;
    }

    public Date getDate() {
        return Date;
    }

    public void setDate(Date Date) {
        this.Date = Date;
    }

    @Override
    public String toString() {
        return "Communaute{" + "Id=" + Id + ", Nom=" + Nom + ", Description=" + Description + ", Type=" + Type + ", Location=" + Location + ", Date=" + Date + '}';
    }

   

  





}
