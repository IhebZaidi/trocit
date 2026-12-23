/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trocit3;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Customer;
import java.sql.Date;
import java.sql.SQLException;
import models.Don;
import models.association;
import models.cagnotte;
import models.famille;
import service.Donservice;
import service.associationservice;
import service.cagnotteservice;
import service.familleservice;

/**
 *
 * @author barranihamza
 */
public class Trocit3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException, StripeException {
        
        //crud don 
               
               
        //Donservice  ds = new Donservice ();
        //associationservice  as = new associationservice ();
        
        
        //association a  = new association("vert", "125","aaaaa","vbeufdvbu","fedi");
        //as.ajoutAssociation(a);
       
       familleservice fs = new familleservice();
       famille f = new famille(2,1,"bizert",0);
       //System.out.print(fs.affichDon());
             
       
       cagnotteservice cs = new cagnotteservice();
        //System.out.print(cs.affichDon());
       //cs.ajoutmantant(5);
       //System.out.print(cs.calculateSum());
       //fs.ajoutfamille(f);
       //System.out.print(fs.getTotalID());
       //System.out.print(fs.calculerPriorite(9)*(cs.calculateSum()/(fs.getTotalID()*3)));
       
       
       
       
        
        
       
       //Date date = new Date(22,2,5);
       
       
       //cagnotteservice cs = new cagnotteservice();
       //cagnotte c = new cagnotte(200);
       //cs.ajoutmantant(100);
       //System.out.print(a);
       
       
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
