/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.trocit;

import Models.Communaute;
import Models.Club;
import Services.CommunauteServices ;
import Services.ClubServices;
import java.sql.Date;



public class Trocit {

    public static void main(String[] args) {
       CommunauteServices  ps = new CommunauteServices ();
       Date date = new Date(2022,12,02);
        Communaute c = new Communaute ("BigData","aaaa", "IT","tunis",date);
        Communaute c1 = new Communaute ("Informatique","bbbb", "Science","Médenine",date);
        Communaute c2 = new Communaute ("BigData","cccc", "Gestion","Sousse",date);
       
        //ps.ajouterCommunaute(c);
        //ps.ajouterCommunaute(c1);
        //ps.ajouterCommunaute(c2);
        System.out.println("///////////////////////");
        ps.afficherCommunaute().forEach(System.out::println);
        System.out.println("///////////////////////");
        //ps.trie().forEach(System.out::println);
          //System.out.println("///////////////////////");
       //ps.recherche("BigData").forEach(System.out::println);
        //System.out.println("///////////////////////");
       //ps.getbyid(2).forEach(System.out::println);   
       //ps.supprimerCommunaute(5);
       //ps.supprimerCommunaute(6);
       //ps.supprimerCommunaute(7);
       //ps.supprimerCommunaute(4);
    // ps.modifierCommunaute(c1,6);
     //ps.modifierCommunaute(c, 5);
     //ps.modifierCommunaute(c2, 7);
     
     ClubServices ps1 =new ClubServices();
     Club C =new Club("Innovation Geeks","Iheb_Zaidi",10,"FR",8);
     Club C1 =new Club("dev","Yassine_Boulares",10,"TN",9);

     Club C2 =new Club("devops","Hama",12,"FR",10);
     
     ps1.ajouterClub(C);
     ps1.ajouterClub(C1);
     ps1.ajouterClub(C2);
     //ps1.supprimerClub(1);
     //ps1.supprimerClub(2);
     
     
     
        
         
        ps1.afficherClub().forEach(System.out::println);
        
    }
}

