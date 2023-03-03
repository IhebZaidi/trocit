/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;


/**
 *
 * @author barranihamza
 */
public class association {
    
    private int id;
    private String nom;
    private String adresse;
    private String metier; 
    private String image;
    private String responsable;

    public association() {
    }

    public association(String nom, String adresse, String metier, String image, String responsable) {
        this.nom = nom;
        this.adresse = adresse;
        this.metier = metier;
        this.image = image;
        this.responsable = responsable;
    }

    public association(String nom, String adresse, String image, String responsable) {
        this.nom = nom;
        this.adresse = adresse;
        this.image = image;
        this.responsable = responsable;
    }

    public association(int id, String nom, String adresse, String metier, String image, String responsable) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
        this.metier = metier;
        this.image = image;
        this.responsable = responsable;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getMetier() {
        return metier;
    }

    public void setMetier(String metier) {
        this.metier = metier;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    @Override
    public String toString() {
        return "association{" + "id=" + id + ", nom=" + nom + ", adresse=" + adresse + ", metier=" + metier + ", image=" + image + ", responsable=" + responsable + '}';
    }

    
    
    
}
