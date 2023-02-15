/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.trocit;

import Models.Expertise;
import Services.ExpertiseService;
//import Services.RapportService;
//import Models.Rapport;
import java.sql.Date;

/**
 *
 * @author MSI
 */
public class TROCIT {
    
         public static void main(String[] args) {
        Date date = new Date (12 ,10,2022); 
     ExpertiseService  es = new ExpertiseService  ();
        Expertise e = new Expertise("salam", "notre titre",date );
         Expertise e1 = new Expertise("JA ", "NO",date );
        
        
      //es.ajouterexpertise(e);
      // es.afficherexpertise().forEach(System.out::println); 
      //es.supprimerexpertise(1);
      // es.modifierexpertise(e, 3);
      //es.recherche("No").forEach(System.out::println);
      // es.trie().forEach(System.out::println);
       es.getbyid(3).forEach(System.out::println);  
      
      //////////////////////////////////////////////////////////////
     // RapportService rs = new RapportService ();
       //Rapport r = new Rapport("un titre", "gdsgds",date,"wallpaper");
       //rs.ajouterapport(r);
         //rs.afficherrapport().forEach(System.out::println); 
      //rs.supprimerrapport(2);
      // rs.modifierexpertise(r, 3);
      //rs.recherche("No").forEach(System.out::println);
      // rs.trie().forEach(System.out::println);
       es.getbyid(3).forEach(System.out::println);  
      
        
    }
         
     
    }

