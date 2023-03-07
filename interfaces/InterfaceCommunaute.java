/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;
import java.util.List;
import Models.Communaute;


/**
 *
 * @author Iheb
 */
public interface InterfaceCommunaute {
      //CRUD
    //1:Create
    public void ajouterCommunaute(Communaute c);
    //2: Read
    public List<Communaute> afficherCommunaute();
    
    public List<Communaute> trie();
     
    public List<Communaute> recherche(String Nom);
     
    public List<Communaute> getbyid(int Id);
    
    public void supprimerCommunaute(int c) ;
    
    public void modifierCommunaute(Communaute c,int x) ;
    
    
    
    
}
    