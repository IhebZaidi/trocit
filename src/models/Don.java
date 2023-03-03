/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import java.sql.Date;
/**
 *
 * @author barranihamza
 */
public class Don {
    
    private int id_don ;
    private String produit ;
    private String image ;
    private String description;
    private Date date;
    private int jeton; 
    private String nom;
    private int id_association;
    private association association;

    public Don() {
    }

    public Don(String produit, String image, String description, Date date, int jeton, String nom) {
        this.produit = produit;
        this.image = image;
        this.description = description;
        this.date = date;
        this.jeton = jeton;
        this.nom = nom;
    }

    public Don(String produit, String image, String description, Date date, int jeton, String nom, int id_association, association association) {
        this.produit = produit;
        this.image = image;
        this.description = description;
        this.date = date;
        this.jeton = jeton;
        this.nom = nom;
        this.id_association = id_association;
        this.association = association;
    }

    public Don( String produit, String image, String description, Date date, int jeton, String nom, int id_association) {
       
        this.produit = produit;
        this.image = image;
        this.description = description;
        this.date = date;
        this.jeton = jeton;
        this.nom = nom;
        this.id_association = id_association;
    }

    public Don(int id_don, String produit, String image, String description, Date date, int jeton, String nom, int id_association, association association) {
        this.id_don = id_don;
        this.produit = produit;
        this.image = image;
        this.description = description;
        this.date = date;
        this.jeton = jeton;
        this.nom = nom;
        this.id_association = id_association;
        this.association = association;
    }

    public int getId_don() {
        return id_don;
    }

    public void setId_don(int id_don) {
        this.id_don = id_don;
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

    public int getId_association() {
        return id_association;
    }

    public void setId_association(int id_association) {
        this.id_association = id_association;
    }

    public association getAssociation() {
        return association;
    }

    public void setAssociation(association association) {
        this.association = association;
    }

    @Override
    public String toString() {
        return "Don{" + "id_don=" + id_don + ", produit=" + produit + ", image=" + image + ", description=" + description + ", date=" + date + ", jeton=" + jeton + ", nom=" + nom + ", id_association=" + id_association + '}';
    }

    
   

    

    
    
    
}
