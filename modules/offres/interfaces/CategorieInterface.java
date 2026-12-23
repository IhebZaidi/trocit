/*
<<<<<<< HEAD
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

import java.util.List;
import models.Categorie;


/**
 *
 * @author Root
 */


import java.util.List;
import models.Categorie;


public interface CategorieInterface {
    public void ajouterCategorie(Categorie c);
    public List<Categorie> afficherCategorie();
    public void modifierCategorie(String nom,String descriptionValeur ); 
    public void supprimerCategorie(String nom); 
    public List<Categorie> ChercherCategorie(String nom); 

    public Categorie CategorieGetById(String nom); 
    public List<Categorie> trierCategorie();
    public List<String> affichercategorieId();



}
