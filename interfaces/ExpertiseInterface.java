/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import models.Expertise;

import java.util.List;
import models.Offre;

/**
 *
 * @author MSI
 */
public interface ExpertiseInterface {
     //CRUD
    //1:Create
    public void ajouterexpertise(Expertise e,Offre o);
    //2: Read
    public List<Expertise> afficherexpertise();
    //3:Delete
    public void supprimerexpertise(int id_expertise);
    //4:Modify
    public void modifierexpertise(Expertise e,int x) ;
    //Search
     public List<Expertise> recherche(String titre);
     //Sort
       public List<Expertise> trie();
       //getbyid
        public List<Expertise> getbyid(int id_expertise);
        

     public List<Integer> afficherexpertiseId();
    
}
