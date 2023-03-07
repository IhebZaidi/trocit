/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

import java.util.List;
import Models.Troc;

/**
 *
 * @author Youssef
 */
public interface TrocInterface {
    
     //add
    public void addTroc(Troc t);    
    //list : select
    public List<Troc> fetchTrocs();
    
    //remove
    public void RemoveTroc(int t);
    
    public List<Troc> refreshTroc();
    
    public void modifierTroc(Troc t,int x) ;
    
    public List<Troc> recherche(String nom);
    
    public List<Troc> getbyid(int id);
    
    public List<Troc> trie();
           

    
    
    
    // public void affecterTroc(Troc t, Livreur l);
    
    
}
