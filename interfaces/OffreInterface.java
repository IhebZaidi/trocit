/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import models.Offre;
import util.MaConnexion;
import java.util.Date;
import models.Categorie;
/**
 *
 * @author Root
 */
public interface OffreInterface {
     public void ajouterOffre(Offre o,Categorie c);
     public List<Offre> afficherOffre();
     public void modifierOffre(int id ,String who,String valeur); 
     public void supprimerOffre(int id); 
     public List<Offre> ChercherOffre(String who , String valeur); 
     public List<Offre> OffreGetById(int id );
     public List<Offre> trierOffre();
} 
