/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;


import models.Expertise;
import models.Rapport;
import java.util.List;

/**
 *
 * @author MSI
 */
public interface RapportInterface {
    //CRUD
    //1:Create
    public void ajouterapport(Rapport r,Expertise e );  
 
    //2: Read
    public List<Rapport> afficherrapport();
    //3:Delete
    public void supprimerrapport(int y);
    //4:Modify
    public void modifierrapport(Rapport r,int x) ;
    //Search
     public List<Rapport> recherche(String Titre_rapport);
     //Sort
       public List<Rapport> trie();
       //getbyid
        public List<Rapport> getbyid(int reference);
        
        public List<Integer> afficherRapportRef();
    
}
