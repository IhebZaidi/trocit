/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.trocit;
import models.User;
import models.Wallet;
import services.Userservices ;
import services.Walletservices ;
import utilities.Connexion;


/**
 *
 * @author ncib
 */
public class Trocit {

    public static void main(String[] args) {
        
 
        
       //crud user 
       
        Userservices  ps = new Userservices ();
        User p = new User("fedi", "ncib", 12345, "fedi@ncib","tunis","0000","homme","troqueur");
        User p1 = new User("youssef", "doukali", 12345, "fedi@ncib","tunis","0000","homme","troqueur");
        User p2 = new User("Haithem", "00i", 12345, "000","000","0000","homme","troqueur");
   
        ps.ajouteruser(p);
        ps.ajouteruser(p1);
        ps.ajouteruser(p2);
        System.out.println("-----list d'utlisateur-----");
        ps.afficheruser().forEach(System.out::println); 
        System.out.println("-----list d'utlisateur trier-----");
        ps.trie_user().forEach(System.out::println);
    
        System.out.println("---recherche---");
        ps.recherche_user("ncib").forEach(System.out::println);
        System.out.println("---getbyid----");
        ps.getbyid_user(47).forEach(System.out::println);   
        System.out.println("---affichage aprés modifaction---");
        ps.modifieruser(p,42);
        ps.afficheruser().forEach(System.out::println); 
        System.out.println("---affichage aprés delete---");
        ps.supprimeruser(38);
        ps.afficheruser().forEach(System.out::println);
          
          
         
          
      //crud wallet 
      
        Walletservices  ws = new Walletservices ();
        Wallet w = new Wallet(100,1,"20/01/2023");
        Wallet w1 = new Wallet(150,2,"20/01/2024");
        ws.ajouterwallet(w);
        ws.ajouterwallet(w1);
  
        System.out.println("-----list wallet-----");
        ws.afficherWallet().forEach(System.out::println); 
        System.out.println("-----list wallet trier-----");
        ws.trie_wallet().forEach(System.out::println);
        System.out.println("---getbyid----");
        ws.getbyid_wallet(4).forEach(System.out::println);   
        System.out.println("---affichage aprés modifaction---");
        ws.modifierwallet(w1,4);
        ws.afficherWallet().forEach(System.out::println); 
        System.out.println("---affichage aprés delete---");
        ws.supprimerwallet(14);
        ws.afficherWallet().forEach(System.out::println);
        
        
     }
}
