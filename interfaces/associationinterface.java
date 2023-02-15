/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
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
    
  
    //2: Read
    public List<association> affichAssociation();
  
   
    
     public List<association> tri();
     
     public List<association> recherch(String nom);
     
     public List<association> getid(int id);
    
    public void supprimeAssociation(int a) ;
    
    public void modifierAssociation(association a,int x) ;
}
