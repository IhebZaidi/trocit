/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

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
    private int id_expertise;
    private Expertise expertise;

    public Rapport() {
    }

    public Rapport(int reference, String titre_rapport, String description_produit, Date date_rapport,int id_expertise, Expertise expertise) {
        this.reference = reference;
        this.titre_rapport = titre_rapport;
        this.description_produit = description_produit;
        this.date_rapport = date_rapport;  
        this.id_expertise= id_expertise;
        this.expertise =  expertise;
    }

    
    public Rapport(String titre_rapport, String description_produit, Date date_rapport,int id_expertise,Expertise expertise) {
        this.titre_rapport = titre_rapport;
        this.description_produit = description_produit;
        this.date_rapport = date_rapport;
        this.id_expertise= id_expertise;
        this. expertise =  expertise;
        
    }

    public Rapport(String titre_rapport, String description_produit, Date date_rapport, int id_expertise) {
        this.titre_rapport = titre_rapport;
        this.description_produit = description_produit;
        this.date_rapport = date_rapport;
        this.id_expertise = id_expertise;
    }

    public Rapport(String un_titre, String gdsgds, Date valueOf) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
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

    public int getId_expertise() {
        return id_expertise;
    }

    public void setId_expertise(int id_expertise) {
        this.id_expertise = id_expertise;
    }
    

    @Override
    public String toString() {
        return "Rapport{" + " titre_rapport=" + titre_rapport + ", description_produit=" + description_produit + ", date_rapport=" + date_rapport +'}';
    }

    

    
    
}
