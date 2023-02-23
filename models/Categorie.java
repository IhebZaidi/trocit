/*
<<<<<<< HEAD
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
=======
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
>>>>>>> d556461376fc1240599623f9d26863882383bc97
 */
package models;

/**
 *
 * @author Root
 */
public class Categorie {
    private String nom; 
    private String description; 
 
    public Categorie(){
        
    }
    public Categorie( String nom, String description) {
        this.nom = nom;
        this.description = description;
        
    }



    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }



    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDescription(String description) {
        this.description = description;
    }



    @Override
    public String toString() {
        return "Categorie{description=" + description + '}'+"\n";

       
    }
    
    
}
