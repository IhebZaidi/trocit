/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

import models.association;
import java.util.List;
/**
 *
 * @author barranihamza
 */
public interface associationinterface {
    
    public void ajoutAssociation(association a);
    
    public List<Integer> affichAssociationID();
 
    public List<association> affichAssociation();
  
   
    
     public List<association> tri();
     
     public List<association> recherch(String nom);
     
     public List<association> getid(int id);
    
    public void supprimeAssociation(int a) ;
    
    public void modifierAssociation(association a,int x) ;

}
