/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

import models.Don;
import java.util.List;

/**
 *
 * @author barranihamza
 */
public interface doninterface {
    
    public void ajoutDon(Don d);
    
  
    public List<Don> affichDon();
  
   
    
     public List<Don> trie();
     
     public List<Don> recherche(String nom);
     
     public List<Don> getbyid(int id);
    
    public void supprimeDon(int d) ;
    
    public void modifierDon(Don d,int x) ;
}
