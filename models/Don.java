/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.sql.Date;

/**
 *
 * @author barranihamza
 */
public class Don {
    
    private int id ;
    private String produit ;
    private String image ;
    private String description;
    private Date date;
    private int jeton; 
    private String nom;
//constructeur pa defaut

    public Don() {
    }

   
    
 //constructeur avec id

    public Don(int id, String produit, String image, String description, Date date, int jeton, String nom) {
        this.id = id;
        this.produit = produit;
        this.image = image;
        this.description = description;
        this.date = date;
        this.jeton = jeton;
        this.nom = nom;
    }

    //constructeur sans id

    public Don(String produit, String image, String description, Date date, int jeton, String nom) {
        this.produit = produit;
        this.image = image;
        this.description = description;
        this.date = date;
        this.jeton = jeton;
        this.nom = nom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProduit() {
        return produit;
    }

    public void setProduit(String produit) {
        this.produit = produit;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getJeton() {
        return jeton;
    }

    public void setJeton(int jeton) {
        this.jeton = jeton;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "Don{" + "id=" + id + ", produit=" + produit + ", image=" + image + ", description=" + description + ", date=" + date + ", jeton=" + jeton + ", nom=" + nom + '}';
    }
   
    
    
    
}

