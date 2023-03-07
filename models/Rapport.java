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
public class Rapport {
    private int reference;
    private String titre_rapport;
    private String description_produit;
    private Date date_rapport;
  //  private int id_expertise;
    private Expertise expertise;
    private String etat_rapport;

    public Rapport() {
    }

    public Rapport(int reference, String titre_rapport, String description_produit, Date date_rapport, Expertise expertise,String etat_rapport) {
        this.reference = reference;
        this.titre_rapport = titre_rapport;
        this.description_produit = description_produit;
        this.date_rapport = date_rapport;  
       // this.id_expertise= id_expertise;
        this.expertise =  expertise;
        this.etat_rapport= etat_rapport;
    }

    
   public Rapport(String titre_rapport, String description_produit, Date date_rapport,Expertise expertise,String etat_rapport) {
        this.titre_rapport = titre_rapport;
        this.description_produit = description_produit;
        this.date_rapport = date_rapport;
      //  this.id_expertise= id_expertise;
        this.expertise =  expertise;
        this.etat_rapport= etat_rapport;
        
    }



   

    public int getReference() {
        return reference;
    }

    public String getTitre_rapport() {
        return titre_rapport;
    }

    public String getDescription_produit() {
        return description_produit;
    }

    public Date getDate_rapport() {
        return date_rapport;
    }

    
    
      public Expertise getExpertise() {
        return expertise;
    }

    public void setReference(int reference) {
        this.reference = reference;
    }

    public void setTitre_rapport(String titre_rapport) {
        this.titre_rapport = titre_rapport;
    }

    public void setDescription_produit(String description_produit) {
        this.description_produit = description_produit;
    }

    public void setDate_rapport(Date date_rapport) {
        this.date_rapport = date_rapport;
    }

    
     public void setExpertise( Expertise expertise) {
        this.expertise = expertise;
    }

    public String getEtat_rapport() {
        return etat_rapport;
    }

    public void setEtat_rapport(String etat_rapport) {
        this.etat_rapport = etat_rapport;
    }

    @Override
    public String toString() {
        return "Rapport{" + "reference=" + reference + ", titre_rapport=" + titre_rapport + ", description_produit=" + description_produit + ", date_rapport=" + date_rapport + ", expertise=" + expertise + ", etat_rapport=" + etat_rapport + '}';
    }


    

   

    

    
    
}
