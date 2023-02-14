/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import models.Categorie;

/**
 *
 * @author Root
 */
public interface CategorieInterface {
    public void ajouterCategorie(Categorie c);
    public List<Categorie> afficherCategorie();
    public void modifierCategorie(String nom,String descriptionValeur ); 
    public void supprimerCategorie(String nom); 
    public List<Categorie> ChercherCategorie(String nom); 
    public List<Categorie> CategorieGetById(String nom ); 
    public List<Categorie> trierCategorie();

}
