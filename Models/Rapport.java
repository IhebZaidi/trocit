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
    private String image;

    public Rapport() {
    }

    public Rapport(int reference, String titre_rapport, String description_produit, Date date_rapport, String image) {
        this.reference = reference;
        this.titre_rapport = titre_rapport;
        this.description_produit = description_produit;
        this.date_rapport = date_rapport;
        this.image = image;
    }

    
    public Rapport(String titre_rapport, String description_produit, Date date_rapport, String image) {
        this.titre_rapport = titre_rapport;
        this.description_produit = description_produit;
        this.date_rapport = date_rapport;
        this.image = image;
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

    public String getImage() {
        return image;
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

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return "Rapport{" + "reference=" + reference + ", titre_rapport=" + titre_rapport + ", description_produit=" + description_produit + ", date_rapport=" + date_rapport + ", image=" + image + '}';
    }
    
    
    
    
}
