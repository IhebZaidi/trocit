/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trocit3;

import java.sql.Date;
import models.Don;
import models.association;
import service.Donservice;
import service.associationservice;

/**
 *
 * @author barranihamza
 */
public class Trocit3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //crud don 
               
               
        Donservice  ds = new Donservice ();
        associationservice  as = new associationservice ();
        
        
        association a  = new association("vert", "125","aaaaa","vbeufdvbu","fedi");
        as.ajoutAssociation(a);
       

        
        
       
       Date date = new Date(22,2,5);
        //Don d1  = new Don( "iheb", "125","aaaaa",date,5,"fedi",19);
        //Don d2 = new Don( "hhhhh", "145","bbbbb",date,0,"iheb",a);
        
        
       
       
        //ds.ajoutDon(d1 );
        
        //ds.ajoutDon(d2 );
             
        
        /* System.out.println("-----list des dons-----");
        ds.affichDon().forEach(System.out::println);
        
        
        System.out.println("-----list des don trier-----");
        ds.trie().forEach(System.out::println);
        
        
        System.out.println("---getbyid---");
        ds.recherche("fedi").forEach(System.out::println);
        
        System.out.println("---recherche---");
        ds.getbyid(12).forEach(System.out::println); 
        
        
        System.out.println("---affichage aprés modifaction---");
        ds.modifierDon(d2,13);
        ds.affichDon().forEach(System.out::println);
        
        System.out.println("---affichage aprés suppression---");
        ds.supprimeDon(25);
        ds.affichDon().forEach(System.out::println);
        
       
       //crud wallet 
      
        
        
        
  
        System.out.println("-----list Association-----");
        as.affichAssociation().forEach(System.out::println); 
        
        
        System.out.println("-----list wallet trier-----");
        as.tri().forEach(System.out::println);
        
        System.out.println("---getbyid----");
        as.getid(4).forEach(System.out::println); 
        
        System.out.println("---recherche---");
        as.getid(12).forEach(System.out::println); 
        
        System.out.println("---affichage aprés modifaction---");
        as.modifierAssociation(a,4);
        as.affichAssociation().forEach(System.out::println); 
        
        System.out.println("---affichage aprés delete---");
        as.supprimeAssociation(14);
        as.affichAssociation().forEach(System.out::println);*/
        
     
    }
    
}
