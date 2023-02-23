/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trocit1;

import Models.Expertise;
import Models.Rapport;
import Services.ExpertiseService;
import Services.RapportService;
import java.sql.Date;
import java.time.LocalDate;

/**
 *
 * @author MSI
 */
public class Trocit1 {
    public static void main(String[] args) {
    LocalDate localDate = LocalDate.now();       
    ExpertiseService  es = new ExpertiseService  ();
     Expertise e = new Expertise(1,"salam", "notre titre",Date.valueOf(localDate) );
       //  Expertise e1 = new Expertise(3,"JA ", "NO",date );
        
        
      //es.ajouterexpertise(e);
      // es.afficherexpertise().forEach(System.out::println); 
      //es.supprimerexpertise(1);
      // es.modifierexpertise(e,3 );
      //es.recherche("No").forEach(System.out::println);
      // es.trie().forEach(System.out::println);
       //es.getbyid().forEach(System.out::println);  
      
      //////////////////////////////////////////////////////////////
     RapportService rs = new RapportService ();
       Rapport r = new Rapport("un titre", "gdsgds",Date.valueOf(localDate),e);
       rs.ajouterapport(r,e);
         //rs.afficherrapport().forEach(System.out::println); 
      //rs.supprimerrapport(2);
      // rs.modifierexpertise(r, );
      //rs.recherche("No").forEach(System.out::println);
      // rs.trie().forEach(System.out::println);
       //es.getbyid().forEach(System.out::println); 
        
    }
         
    
}
