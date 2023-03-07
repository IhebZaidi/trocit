/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;
import java.util.List;
import models.Offre;
import utilities.Connexion;
import java.util.Date;
import models.Categorie;
import models.User;
/**
 *
 * @author Root
 */
public interface OffreInterface {
     public void ajouterOffre(Offre o,Categorie c,User u);
     public List<Offre> afficherOffre();
     public void modifierOffre(Offre o ,int id); 
     public void supprimerOffre(int id); 
     public List<Offre> ChercherOffre(String who , String valeur); 
     public Offre OffreGetById(int id );
     public List<Offre> trierOffre();
     public List<Integer> afficherOffreId();
} 
