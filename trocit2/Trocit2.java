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
import models.Offre;
import models.Categorie;
import services.offreService;
import services.categorieService; 
import java.sql.Date;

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
       /* Date a = new Date(2020-1900,11-1,10);
       Categorie c = new Categorie("wa","testtest");  
       categorieService c1 = new categorieService(); 
       c1.ajouterCategorie(c);
        Userservices ps = new Userservices();
        Walletservices ws = new Walletservices();
        Wallet w5 = new Wallet(2, 100, 1, "20/01/2023");
         User p1 = new User(7,"fahmi", "zeidi", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w5);
        
        
        offreService os= new offreService(); 
        //os.ajouterOffre(o, c,p1);
        //os.modifierOffre(o, 1);
        os.supprimerOffre(13);*/
       Date a = new Date(2020-1900,11-1,10);
       Wallet w5 = new Wallet(2, 100, 1, "20/01/2023");
       Categorie c = new Categorie("wa","testtest");  
        User p1 = new User(7,"fahmi", "zeidi", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w5);
       Offre o = new Offre("Smartphone","bien","Galaxy S22",a,c,p1);
    // juste test 
       String htmlcode="<!DOCTYPE html>\n" +
"<html>\n" +
"  <head>\n" +
"    <meta charset=\"utf-8\">\n" +
"    <title></title>\n" +
"  </head>\n" +
"  <body>\n" +
"    <h2>Salut "+p1.getPrenom()+" "+p1.getNom()+" </h2>\n" +
"    <h3>Nous espérons que vous allez bien</h3>\n" +
"    <h4>nous informons qu'il y a un troquere qui veut troquer avec tois votre troc suivant : </h4>\n<br><br>" +
"    <table border='1'>\n" +
"      <tr>\n" +
"        <th>Titre</th>\n" +
"        <th>Type</th>\n" +
         "<th>Description</th>"+      
         "<th>Date de création</th>"+
         "<th>Catégorie</th>"+ 
"      </tr>\n" +
"      <tr>\n" +
"        <td>"+o.getTitre()+"</td>\n" +
"        <td>"+o.getType()+"</td>\n" +
        "<td>"+o.getDescription()+"</td>\n" +
        "<td>"+o.getDate()+"</td>\n" +       
        "<td>"+o.getCategorie().getNom()+"</td>\n" +
"      </tr>\n" +
"    </table>\n" +
"  </body>\n" +
"</html>";
       offreService os = new offreService(); 
       os.sendMail("user@example.com",htmlcode); 
       // System.out.println(os.afficherOffre());
        //  ws.ajouterwallet(w5);
        // User p = new User("fedi", "ncib", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w5);
       
        // User p1 = new User("youssef", "doukali", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w);
        // User p2 = new User("iheb", "00i", 12345, "000","000","0000","homme","troqueur");
        //ws.ajouterwallet(w5);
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
        
       // ps.Mdp_Oublie("fedi@ncib");
        
        
    }

}
