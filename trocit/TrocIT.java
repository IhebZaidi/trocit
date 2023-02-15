/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trocit;

import Models.Livraison;
import Models.Troc;
import Services.LivraisonService;
import Services.TrocService;
import Utilities.Connexion;
import java.sql.Date;



/**
 *
 * @author Youssef
 */
public class TrocIT {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Date date_c = new Date(2023,8,2);
        Date date_l = new Date(2023,8,4);

         
        TrocService  ps = new TrocService ();
        Troc t,t1;
        t = new Troc(3,3451,2456,27305737,96458508,"HaithemMeddeb","fedi","arianasoghra","fedi","test");
        t1 = new Troc(1,3456,2456,27305737,96458508,"uccef","ala","Ghazla","esprit","test");
        LivraisonService  test = new LivraisonService ();
        Livraison l1,l2;
        l1 = new Livraison(t1,20,date_c,date_l,"Livré");
        
        
        
        test.addLivraison(l1,t);
        // test.fetchLivraisons().forEach(System.out::println); 
        //test.RemoveLivraison(3);
         //test.modifierLivraison(l1,1);
        //test.recherche("Livré").forEach(System.out::println);
        //test.getbyid(2).forEach(System.out::println);   
        //test.trie().forEach(System.out::println);


      // ps.addTroc(t);
        //ps.fetchTrocs().forEach(System.out::println);   
       //ps.RemoveTroc(3);
        //ps.modifierTroc(t1,4);
         //ps.recherche("HaithemMeddeb").forEach(System.out::println);
        //ps.getbyid(4).forEach(System.out::println);   
        //ps.trie().forEach(System.out::println);



    
    }
    
}
