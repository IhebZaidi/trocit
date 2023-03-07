/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.sql.Date;

/**
 *
 * @author MSI
 */
public class Expertise {
    
    private int id_expertise ;
    private String description;
    private String titre;
    private Date date; 
    private Offre offre;
   



    public Expertise() { }

    public Expertise(int id_expertise, String description, String titre,Date date,Offre offre) {
        this.id_expertise = id_expertise;
        this.description = description;
        this.titre = titre;
        this.date = date;
        this.offre = offre;

    }
      public Expertise(String description, String titre,Date date,Offre offre) {
        
        this.description = description;
        this.titre = titre;
        this.date = date;
        this.offre = offre;


    }

 
    //getters and setters
    public int getId_expertise() {
        return id_expertise;
    }

    public void setId_expertise(int id_expertise) {
        this.id_expertise = id_expertise;
    }

   public String getdescription() {
        return description;
    }

    public void setdescription(String description) {
        this.description = description;
    }

    public String gettitre() {
        return titre;
    }

    public void settitre(String titre) {
        this.titre = titre;
    }

 

    public Date getdate() {
        return date;
    }

    public void setdate(Date date) 
{
        this.date = date;
                   }

    public Offre getOffre() {
        return offre;
    }

    public void setOffre(Offre offre) {
        this.offre = offre;
    }
    

    //display

    @Override
    public String toString() {
        return "Expertise{" + "id_expertise=" + id_expertise + ", description=" + description + ", titre=" + titre + ", date=" + date + ", offre=" + offre + '}';
    }

   

}
 

