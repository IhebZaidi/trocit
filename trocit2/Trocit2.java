/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package trocit2;

import models.User;
import models.Wallet;
import services.Userservices;

import services.Walletservices;


/**
 *
 * @author ncib
 */
public class Trocit2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        //crud user 

        Userservices ps = new Userservices();
        Walletservices ws = new Walletservices();
        Wallet w5 = new Wallet(2, 100, 1, "20/01/2023");
        //  ws.ajouterwallet(w5);
        // User p = new User("fedi", "ncib", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w5);
        //User p1 = new User("fahmi", "zeidi", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w5);
        // User p1 = new User("youssef", "doukali", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w);
        // User p2 = new User("iheb", "00i", 12345, "000","000","0000","homme","troqueur");

        // ps.ajouteruser(p);
        //  ps.supprimeruser(55);
        //ps.modifieruser(p1,55);
        //   ps.ajouteruser(p1);
        //   ps.ajouteruser(p2);
        // System.out.println("-----list d'utlisateur-----");
        // ps.afficheruser().forEach(System.out::println); 
        // ps.sendMail("user@example.com","String htmlCode");
              // ps.sendMail("user@example.com","azert");
        // TODO code application logic here
        
        ps.Mdp_Oublie("fedi@ncib");
        
        
    }

}
