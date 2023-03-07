/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

import Models.Livraison;
import Models.Troc;
import java.util.List;

/**
 *
 * @author Youssef
 */
public interface LivraisonInterface {
    
     public void addLivraison(Livraison l);    
    //list : select
    public List<Livraison> fetchLivraisons();
    public List<Livraison> refreshLivraison();

    
    //remove
    public void RemoveLivraison(int l);
    
    public void modifierLivraison(Livraison l,int x) ;
    
    public List<Livraison> recherche(String nom);
    
    public List<Livraison> getbyid(int id);
    
    public List<Livraison> trie();
    
    public String Calcul_Livreur();
    
}
