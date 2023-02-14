/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package trocitapp;
import util.MaConnexion;
import java.sql.*;
import models.Offre;
import models.Categorie;
import services.offreService;
import services.categorieService; 
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
/**
 *
 * @author Root
 */
public class Trocit {

    public static void main(String[] args) {
      //Connection cnx = MaConnexion.getInstance().getCnx(); 
        Date a = new Date(2020-1900,11-1,10);
       Categorie c = new Categorie("IT","testtest");  
       categorieService c1 = new categorieService(); 
      // c1.ajouterCategorie(c);
        System.out.println(c1.ChercherCategorie("IT"));  
        
      Offre o = new Offre("aa","bien","testdescription",a,"IT");
     offreService o2 = new offreService(); 
     // o2.ajouterOffre(o);
        
       //o2.modifierOffre(1, "date", "1945-09-02");
       //System.out.println(o2.trierOffre());
       // System.out.println(o2.afficherOffre());
     // Offre o2 = new Offre("rgh","bien","description22","1990-12-3");
     // date -> string -> date.sql //
          //DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd");  
             //   String t = dateFormat.format(date); 
     //String t="2020-10-2"; 
     // Date d = Date.valueOf(t);
     // java.sql.Date sqlDate = java.sql.Date.valueOf(t); 
       // System.out.println(d);
      // Date a = new Date(1990-1900,25,10);
        // DateFormat date_format = new SimpleDateFormat("yyyy-mm-dd");
        // print date in the specified format
        //String date_string = date_format.format(a);
        //System.out.println(date_string);
       // Date a = new Date(2019-1900,8-1,10); 
   
   //     java.sql.Date sqld= convert(a);
     //   System.out.println(a);
        
        /* offreService o1 = new offreService(); 
      
      System.out.println(o1.ChercherOffre("type", "ergez"));*/
      /* 
    //  o1.ajouterOffre(o2);
      System.out.println(o1.afficherOffre());
     // o1.modifierOffre(1, "titre","aa" );
      o1.supprimerOffre(4);
       System.out.println(o1.afficherOffre());*/
       /*
      // System.out.println(c1.afficherCategorie());
       c1.modifierCategorie("IT", "IThere");
       
       c1.supprimerCategorie("IT");
       System.out.println(c1.afficherCategorie());
      // offreService o1 = new offreService(); 
       // System.out.println(o1.ChercherOffre("titre", "test1"));
       categorieService c1 = new categorieService(); 
        System.out.println(c1.CategorieGetById("games"));
  */
    }
       
}
