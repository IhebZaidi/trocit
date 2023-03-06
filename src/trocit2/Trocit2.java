/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trocit2;

import Models.Club;
import Models.Communaute;
import Services.ClubServices;
import Services.CommunauteServices;
import java.sql.Date;
import java.time.LocalDate;

/**
 *
 * @author Iheb
 */
public class Trocit2 {

    public static void main(String[] args) {
       CommunauteServices  ps = new CommunauteServices ();
        ClubServices  pss = new ClubServices ();
       LocalDate localDate = LocalDate.now();
       //Date date = new Date(2022,12,02);
        Communaute c = new Communaute ("BigData","AAAAAAAA", "IT","tunis",Date.valueOf(localDate));
        Communaute c1 = new Communaute ("Informatiqu","BBB", "Science","Médenine",Date.valueOf(localDate));
        Communaute c2 = new Communaute ("BigData","ccCCC", "Gestion","Sousse",Date.valueOf(localDate));
       Club C =new Club("Innovation Geeks","Iheb_Zaidi",10,"FR");
        //ps.ajouterCommunaute(c);
        //ps.ajouterCommunaute(c1);
        //ps.ajouterCommunaute(c2);
        System.out.println("///////////////////////");
        //ps.afficherCommunaute().forEach(System.out::println);
       
        
        pss.Calcul_Comunaute();
        
        System.out.println("///////////////////////");
        //pss.modifierClub(C, 10);
        //ps.trie().forEach(System.out::println);
          //System.out.println("///////////////////////");
       //ps.recherche("BigData").forEach(System.out::println);
        //System.out.println("///////////////////////");
       //ps.getbyid(11).forEach(System.out::println);   
       //ps.supprimerCommunaute(10);
       //ps.supprimerCommunaute(11);
       //ps.supprimerCommunaute(12);
       //ps.supprimerCommunaute(4);
       //System.out.println("///////////////////////");
     // ps.modifierCommunaute(c2, 13);
     // System.out.println("///////////////////////");
      
      //ps.afficherCommunaute().forEach(System.out::println);
   //  ps.modifierCommunaute(c1,11);
   ////  ps.modifierCommunaute(c2, 13);
     
    //  System.out.println("///////////////////////");
    //    ps.afficherCommunaute().forEach(System.out::println);
       
      //  System.out.println("///////////////////////");
     
   ///  Club C =new Club("Innovation Geeks","Iheb_Zaidi",10,"FR",11);
    // Club C1 =new Club("algobrain","Iheb Zaidi",10,"TN",12);

    // Club C2 =new Club("devops","Yassine",12,"FR",13);
     
    // ps1.ajouterClub(C);
     //ps1.ajouterClub(C1);
     //ps1.ajouterClub(C2);
     //ps1.supprimerClub(3);
     //ps1.supprimerClub(4);
     //ps1.supprimerClub(5);
     //ps1.getbyid(3);
     //ps1.recherche("Iheb Zaidi");
     //ps1.modifierClub(C, 3);
     //ps1.trie().forEach(System.out::println);
     
     
     
        
         
        //ps1.afficherClub().forEach(System.out::println);
        
    }
}


