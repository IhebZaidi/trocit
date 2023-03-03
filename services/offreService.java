/*
<<<<<<< HEAD
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package services;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import interfaces.OffreInterface;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;      
import java.util.logging.Level;
import java.util.logging.Logger;
import models.Offre;
import util.MaConnexion;
import models.Categorie;
/**
 *
 * @author Root
 */
public class offreService implements OffreInterface {
    Connection cnx = MaConnexion.getInstance().getCnx();
    categorieService cs = new categorieService(); 

    public offreService(){
        
    }
      public static java.sql.Date convert(Date d){
            java.sql.Date sd=new java.sql.Date(d.getTime());
            return sd; 
        }
    @Override
    public void ajouterOffre(Offre o,Categorie c) {
     
             try {
            String req = "INSERT INTO `offre`(`titre`, `type`, `description` , `date`,`nom_categorie`) VALUES (?,?,?,?,?)";
            
            /*Statement st = cnx.createStatement();
            st.executeUpdate(req);
            System.out.println("Offre creer avec succes");*/
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, o.getTitre());
            ps.setString(2, o.getType());
            ps.setString(3, o.getDescription());
            ps.setDate(4,convert((Date)o.getDate()));
            ps.setString(5, c.getNom());
            //ps.setDate(4, );
            ps.executeUpdate();
            System.out.println("Offre creer avec succes");
        } catch (SQLException ex) {
        }
    }

        private Offre ajouteroffre(ResultSet rs) {
        Offre o = new Offre();
            try {
           
            o.setId(rs.getInt(1));
            o.setTitre(rs.getString(2));
            o.setType(rs.getString(3));
            o.setDescription(rs.getString(4));
            o.setDate(rs.getDate(5));
            o.setCategorie(cs.CategorieGetById(rs.getString(6)));
        } catch (SQLException ex) {
            Logger.getLogger(offreService.class.getName()).log(Level.SEVERE, null, ex);
        }
            return o ; 
    }

@Override
    public List<Offre> afficherOffre() {
      List<Offre> o = new ArrayList<>();
        try {
            
            String req = "SELECT * FROM offre";
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(req);

                         
                
              
          //  String req2="SELECT `nom` from categorie where nom=?";
            while (rs.next()) {                
                Offre o1  = new Offre();
               // Categorie c = new Categorie();   
              
              /*  o1.setId(rs.getInt(1));
                o1.setTitre(rs.getString(2));
                o1.setType(rs.getString(3));
                o1.setDescription(rs.getString(4));
                o1.setDate(rs.getDate(5));*/
             //   o1.getCategorie().setNom(rs.getString(6));
               o1= ajouteroffre(rs); 
                o.add(o1);

            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        

        
        return o;
    }
  /*public List<Offre>afficherOffreInterface(){
       List<Offre> o = new ArrayList<>();
        try {
            
            String req = "SELECT `titre`,`type`,`description`,`nom_categorie` FROM offre";
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(req);
             Offre o1 = new Offre();
            while (rs.next()) {                
                
             o1.setTitre(rs.getString(1));
            o1.setType(rs.getString(2));
            o11.setDescription(rs.getString(3));
            o.setDate(rs.getDate(5));
            o.setCategorie(cs.CategorieGetById(rs.getString(6)));
               
               o.add(o1);
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
        
        return o;
  }  */

    public void modifierOffre(Offre o,int id  ){
        Connection cnx = MaConnexion.getInstance().getCnx(); 
        //Offre o = new Offre(); 
        String req = "UPDATE offre set titre=?,type=?,description=?,date=?,nom_categorie=? where id=? "; 
           
            
        try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, o.getTitre());
            ps.setString(2, o.getType());
            ps.setString(3,o.getDescription());
            ps.setDate(4, convert((Date)o.getDate()));
            ps.setString(5, o.getCategorie().getNom());
            ps.setInt(6,id );
            ps.executeUpdate();
            System.out.println("Offre modifier avec succée");
        } catch (SQLException ex) {
            Logger.getLogger(offreService.class.getName()).log(Level.SEVERE, null, ex);
        }
           
           
            }
        
        
    
    
    /*public void modifierOffre(int id , String who , String valeur){
        Connection cnx = MaConnexion.getInstance().getCnx(); 
        Offre o = new Offre(); 
        String req = whofn(who); 
      
            if (!req.equals("a")){
           
            try{ 
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setInt(2,id );
            if (who.equals("date")){
             ps.setDate(1, Date.valueOf(valeur));
            }
            else {
            ps.setString(1, valeur);
            }
            
            ps.executeUpdate();
            System.out.println("Offre modifier avec succes!");   
            }catch (SQLException ex) {
            ex.printStackTrace();
        }
            }
        
        else {
            System.out.println("\n [ ! ] Saisir la colone à modifier ");
        }
        
    }
    
       */ 
    

    public void supprimerOffre(int id){
        Offre o = new Offre(); 
        Connection cnx = MaConnexion.getInstance().getCnx(); 
        String req = "DELETE FROM `offre` WHERE `id` = ?;"; 
        PreparedStatement ps; 
        try {
            ps = cnx.prepareStatement(req);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Offre a été supprimer avec succes ");
        } catch (SQLException ex) {
            Logger.getLogger(offreService.class.getName()).log(Level.SEVERE, null, ex);
            
        }
       
        
    }

        public String whofn (String w){


        String req="a"; 
          if (w.equals("titre")){
             req ="SELECT * from `offre` WHERE titre=?";
             }
            else if (w.equals("type")){
             req ="SELECT * from `offre` WHERE type=?";    
            }
             else if (w.equals("description")){
             req ="SELECT * from `offre` WHERE description=?";   
            }

          return req ; 
          
    }
        @Override
    public List<Offre> ChercherOffre(String who, String valeur){
        List<Offre> o = new ArrayList<>(); 

        String req= whofn(who);  

        if (!req.equals("a")){
        try {
            
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, valeur);
            ResultSet rs = ps.executeQuery();
      
            while (rs.next()) {                
                Offre o1  = new Offre();
          //      if (who.equals("titre")){
                o1.setId(rs.getInt(1));
                o1.setTitre(rs.getString(2));
                o1.setType(rs.getString(3));
                o1.setDescription(rs.getString(4));
                o1.setDate(rs.getDate(5));
               // o1.setNomCategorie(rs.getString(6));
               
                o.add(o1);
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        }
        else {
            System.out.println("Verifier votre données !");
        }
        return o ; 
    }

   /* public List<Offre> afficherOffreUtilisateur(){
    
        
    }*/
    
   /* public List<Offre> OffreGetById(int id ){
=======
    public List<Offre> OffreGetById(int id ){
>>>>>>> d556461376fc1240599623f9d26863882383bc97
          List<Offre> o = new ArrayList<>(); 
 
        try {
            String req = "SELECT * from offre WHERE id=?"; 
            PreparedStatement ps = cnx.prepareStatement(req); 
            ps.setInt(1,id) ;
            
            ResultSet rs = ps.executeQuery();
            System.out.println("here 1 ");
            while (rs.next()) {                
                Offre o1  = new Offre();
                o1.setId(id);
                o1.setTitre(rs.getString(2));
                o1.setType(rs.getString(3));
                o1.setDescription(rs.getString(4));
                o1.setDate(rs.getDate(5));
                //o1.setNomCategorie(rs.getString(6));
                o.add(o1);
            }
        }catch (SQLException ex) {
            Logger.getLogger(offreService.class.getName()).log(Level.SEVERE, null, ex);
        }
        
           
        return o;
<<<<<<< HEAD
    }*/

    public Offre OffreGetById(int id){
    Offre o = new Offre();      
    try {
                
                  String req="SELECT * FROM offre where id=?";
                PreparedStatement ps = cnx.prepareStatement(req); 
                ps.setInt(1, id);
                ResultSet rs=ps.executeQuery();
                while(rs.next()){
                    o= ajouteroffre(rs);
                    
                } 
            } catch (SQLException ex) {
                Logger.getLogger(categorieService.class.getName()).log(Level.SEVERE, null, ex);
                
            }
              return o ;
        }

    

    public List<Offre> trierOffre(){
        // par date ; 
        List<Offre> o = new ArrayList<>(); 
        
        String req = "SELECT * FROM `offre` ORDER BY `offre`.`date` ASC"; 
        try{
        Statement st = cnx.createStatement(); 
        ResultSet rs =st.executeQuery(req); 
        while (rs.next()){
            Offre o2 = new Offre(); 
            o2.setId(rs.getInt(1));
            o2.setTitre(rs.getString(2));
            o2.setType(rs.getString(3));
            o2.setDescription(rs.getString(4));
            o2.setDate(rs.getDate(5));
            //o2.setNomCategorie(rs.getString(6));
            o.add(o2); 
        }
        }catch(SQLException ex) {
            Logger.getLogger(offreService.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        return o ; 
    }

        public List<Integer> afficherOffreId(){
            Connection cnx = MaConnexion.getInstance().getCnx();
            List<Integer> liste = new ArrayList<>();
            try {
           
            String req = "SELECT id FROM offre";
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(req);
            while(rs.next()){
                liste.add(rs.getInt(1));
            }
            
            return liste; 
        } catch (SQLException ex) {
            Logger.getLogger(offreService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return liste; 
    }
 



    
    
}
