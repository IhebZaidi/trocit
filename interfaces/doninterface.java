/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import models.Don;
import java.util.List;
/**
 *
 * @author barranihamza
 */
public interface doninterface {
    
     //CRUD
    //1:Create
    public void ajoutDon(Don d);
    
  
    //2: Read
    public List<Don> affichDon();
  
   
    
     public List<Don> trie();
     
     public List<Don> recherche(String nom);
     
     public List<Don> getbyid(int id);
    
    public void supprimeDon(int d) ;
    
    public void modifierDon(Don d,int x) ;
}
