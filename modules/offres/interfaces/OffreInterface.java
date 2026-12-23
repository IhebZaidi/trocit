/*
<<<<<<< HEAD
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
=======
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
>>>>>>> d556461376fc1240599623f9d26863882383bc97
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
     public void modifierOffre(Offre o ,int id); 
     public void supprimerOffre(int id); 
     public List<Offre> ChercherOffre(String who , String valeur); 
     public Offre OffreGetById(int id );
     public List<Offre> trierOffre();
     public List<Integer> afficherOffreId();
} 
   
 
