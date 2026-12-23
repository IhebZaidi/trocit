/*
<<<<<<< HEAD
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trocitapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

import util.MaConnexion;
import java.sql.*;
import models.Offre;
import models.Categorie;
import services.offreService;
import services.categorieService; 
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import services.clickService;
import javafx.application.Application;
import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;


/**
 *
 * @author Root
 */
public class Trocit {


    
    public static void main(String[] args) {
 
      /*  Date a = new Date(2020-1900,11-1,10);
       Categorie c = new Categorie("wa","testtest");  
       categorieService c1 = new categorieService(); 
       c1.ajouterCategorie(c);
        System.out.println(c1.ChercherCategorie("IT"));  
        
      Offre o = new Offre("aaeszf","bien","testdescription",a,c);
     offreService o2 = new offreService(); 
     // o2.ajouterOffre(o,c);
        System.out.println(o2.afficherOffre());
      */  
        clickService css = new clickService();
        css.ajouterClick(17,1);
        System.out.println(css.checkClick(11, 1));
        
       //o2.modifierOffre(1, "date", "1945-09-02");
       //System.out.println(o2.trierOffre());
       // System.out.println(o2.afficherOffre());
     // Offre o2 = new Offre("rgh","bien","description22","1990-12-3");
    //System.out.println(c1.afficherCategorie());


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

