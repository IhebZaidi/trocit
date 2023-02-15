/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.trocit;
import java.sql.Date;
import models.Don;
import models.association;
import service.Donservice;
import service.associationservice;
import utilities.Connexion;


/**
 *
 * @author barranihamza
 */
public class Trocit {

    public static void main(String[] args) {
       Donservice  ps = new Donservice ();
       Date date = new Date(22,2,5);
        Don d  = new Don( "vvvv", "125","aaaaa",date,5,"fedi");
        Don d1 = new Don( "ffff", "145","bbbbb",date,0,"iheb");
        Don d2 = new Don( "hhhhh", "135","cccccc",date,12,"youssef");
        
        associationservice as = new associationservice ();
        association a  = new association( "red", "125","aaaaa","vbeufdvbu","fedi");
        association a1  = new association( "blue", "145","bbbbb","sdhbsb","iheb");
        association a2 = new association( "black", "135","cccccc","hcbaeizf","youssef");
        
        //as.ajoutAssociation(a);
        //as.ajoutAssociation(a1);
        //as.ajoutAssociation(a2);
        
        //ps.ajoutDon(d);
        //ps.ajoutDon(d1);
        //ps.ajoutDon(d2);
      
     ps.affichDon().forEach(System.out::println); 
     System.out.println("///////////////////////");
        ps.trie().forEach(System.out::println);
          System.out.println("///////////////////////");
       ps.recherche("fedi").forEach(System.out::println);
        System.out.println("///////////////////////");
       ps.getbyid(12).forEach(System.out::println); 
       System.out.println("///////////////////////");
      ps.modifierDon(d2,13);
       //ps.affichDon().forEach(System.out::println); 
        
       
       as.affichAssociation().forEach(System.out::println); 
     System.out.println("///////////////////////");
        as.tri().forEach(System.out::println);
          System.out.println("///////////////////////");
       as.recherch("red").forEach(System.out::println);
        System.out.println("///////////////////////");
       as.getid(7).forEach(System.out::println); 
       System.out.println("///////////////////////");
      as.modifierAssociation(a2,13);
    }
}
