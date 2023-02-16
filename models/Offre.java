/*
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

    public String getTitre() {
        return titre;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public Date getDate() {
        return date;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    
    public Categorie getCategorie() {
        return categorie;
    }

    /* public String getNomCategorie() {
    return nomCategorie;
    }
    public void setNomCategorie(String nomCategorie) {
    this.nomCategorie = nomCategorie;
    }*/
    public void setCategorie(Categorie categorie) {    
        this.categorie = categorie;
    }

    @Override
    public String toString() {
        return "Offre{" + "id=" + id + ", titre=" + titre + ", type=" + type + ", description=" + description + ", date=" + date +"\n";
    }



  
    
    
}
