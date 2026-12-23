/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import Models.Club;
import java.util.List;

/**
 *
 * @author Iheb
 */
public interface InterfaceClub {
       //CRUD
    //1:Create
    public void ajouterClub(Club c);
    //2: Read
    public List<Club> afficherClub();
    
    public List<Club> trie();
     
    public List<Club> recherche(String Nom);
     
    public List<Club> getbyid(int Id);
    
    public void supprimerClub(int c) ;
    
    public void modifierClub(Club c,int x) ;
    
    public String Calcul_Comunaute();
    
}
