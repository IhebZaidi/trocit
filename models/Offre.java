/*

 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
=======
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template

 */
package models;
import java.util.Date;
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
    public Offre(){
        //categorie.setNom(type);
        
    }


    public Offre(int id, String titre, String type, String description, Date date, Categorie categorie) {
        this.id = id;
        this.titre = titre;
        this.type = type;
        this.description = description;
        this.date = date;
        this.categorie = categorie;
    }

     
    public Offre(String titre, String type, String description, Date date,Categorie categorie ) {
        this.titre = titre;
        this.type = type;
        this.description = description;
        this.date = date;
        this.categorie=categorie;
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

    


    @Override
    public String toString() {
        return "Offre{titre=" + titre + ", type=" + type + ", description=" + description + ", date=" + date + ", categorie=" + categorie + '}'+'\n';

    }





  
    
    
}
  
    
    

