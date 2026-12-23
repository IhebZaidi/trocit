/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import java.util.Date;
import models.User;
/**
 *
 * @author Root
 */
public class Offre {
    private int id ; 
    private String titre ; 
    private String type ; 
    private String description; 
    private Date date;
    
    //private String nomCategorie;
    private Categorie categorie; 
     private User user;
    public Offre(){
        //categorie.setNom(type);
        
    }


    public Offre(int id, String titre, String type, String description, Date date, Categorie categorie,User user) {
        this.id = id;
        this.titre = titre;
        this.type = type;
        this.description = description;
        this.date = date;
        this.categorie = categorie;
        this.user=user;
    }

     
    public Offre(String titre, String type, String description, Date date,Categorie categorie,User user ) {
        this.titre = titre;
        this.type = type;
        this.description = description;
        this.date = date;
        this.categorie=categorie;
        this.user=user;
    }

    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public String getTitre() {
        return titre;
    }


    public void setTitre(String titre) {
        this.titre = titre;
    }


    public String getType() {
        return type;
    }


    public void setType(String type) {
        this.type = type;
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


    public Categorie getCategorie() {
        return categorie;
    }


    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Offre{titre=" + titre + ", type=" + type + ", description=" + description + ", date=" + date + ", categorie=" + categorie + "}";
    }

    








  
    
    
}
  
    
    


