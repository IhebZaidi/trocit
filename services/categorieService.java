/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package services;

import controller.ClientitemController;
import controller.WelcomeController;
import interfaces.CategorieInterface;
import java.util.List;
import models.Categorie;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import utilities.Connexion;
/**
 *
 * @author Root
 */
public class categorieService implements CategorieInterface {
        Connection cnx = Connexion.getInstance().getCnx(); 

    public categorieService() {
    }



    public void ajouterCategorie(Categorie c) {
                try {
            String req = "INSERT INTO `categorie`(`nom`, `description`) VALUES (?,?)";
            /*Statement st = cnx.createStatement();
            st.executeUpdate(req);
            System.out.println("Offre creer avec succes");*/
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, c.getNom());
            ps.setString(2, c.getDescription());
            ps.executeUpdate();
            System.out.println("Categorie creer avec succes");
        } catch (SQLException ex) {
        }
    }

public Categorie ajoutercategorie(ResultSet rs){
     Categorie c = new Categorie();        
    try {
               
                c.setNom(rs.getString(1));
                c.setDescription(rs.getString(2));
            } catch (SQLException ex) {
                Logger.getLogger(categorieService.class.getName()).log(Level.SEVERE, null, ex);
            }
    
    
    return c; 
}
    



    public List<Categorie> afficherCategorie() {
        List<Categorie> c = new ArrayList<>();
        try {
            
            String req = "SELECT * FROM categorie";
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(req);
            while (rs.next()) {                
                Categorie c1  = new Categorie();
                c1.setNom(rs.getString(1));
                c1.setDescription(rs.getString(2));
                c.add(c1);
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
        return c; 
    }


    

    public void modifierCategorie(String nom, String descriptionValeur) {
        Connection cnx = Connexion.getInstance().getCnx(); 
        String req = "UPDATE categorie SET `description`=? WHERE nom=?";
        try{
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, descriptionValeur);
            ps.setString(2,nom );
                //System.out.println(o.getId());
            ps.executeUpdate();
            System.out.println(" Categorie modifier avec succes!");   
            }catch (SQLException ex) {
            ex.printStackTrace();
        }
    }




    public void supprimerCategorie(String nom) {
        Connection cnx = Connexion.getInstance().getCnx(); 
        String req = "DELETE from `categorie` where nom=?  "; 
        try {
            PreparedStatement ps = cnx.prepareStatement(req); 
            ps.setString(1, nom);
            ps.executeUpdate();
            System.out.println("Categorie à supprimer avec succes ");
        }catch(SQLException ex){
            ex.printStackTrace(); 
        }  
    }
    


      

    public List<Categorie> ChercherCategorie(String nom){
        List<Categorie> c = new ArrayList<>(); 
        String req = "SELECT * from categorie where nom=?"; 
       
        try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, nom);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {                
              Categorie c1  = new Categorie();
               
              c1.setNom(rs.getString(1));
              c1.setDescription(rs.getString(2));
               
              c.add(c1);
            }
            
        }catch (SQLException ex) {
            ex.printStackTrace();
        }
        return c ; 
        }

public Categorie CategorieGetById(String nom){
    Categorie c = new Categorie();       
    try {
                
                String req="SELECT * FROM categorie where nom=?";
                PreparedStatement ps = cnx.prepareStatement(req); 
                ps.setString(1, nom);
                ResultSet rs=ps.executeQuery();
                while(rs.next()){
                    c= ajoutercategorie(rs);
                    
                } 
              
            } catch (SQLException ex) {
                Logger.getLogger(categorieService.class.getName()).log(Level.SEVERE, null, ex);
            }
              return c ;
}
       
  /*  public List<Categorie> CategorieGetById(String nom ){


       
    public List<Categorie> CategorieGetById(String nom ){

          List<Categorie> c = new ArrayList<>(); 
 
        
            String req = "SELECT * from categorie WHERE nom=?"; 
            PreparedStatement ps; 
            try {
                ps = cnx.prepareStatement(req);
            
            ps.setString(1,nom) ;
            
            ResultSet rs = ps.executeQuery();
            
            System.out.println("here 1 ");
            while (rs.next()) {                
                Categorie c1 = new Categorie();
                c1.setNom(nom);
                c1.setDescription(rs.getString(2));
                c.add(c1);
            }
             }
        catch (SQLException ex) {
                Logger.getLogger(categorieService.class.getName()).log(Level.SEVERE, null, ex);
            }
        
           
        return c;

    }*/

    

      public List<Categorie> trierCategorie(){
     
        List<Categorie> c = new ArrayList<>(); 
        
        String req = "SELECT * FROM `categorie` ORDER BY `categorie`.`nom` ASC"; 
        try{
        Statement st = cnx.createStatement(); 
        ResultSet rs =st.executeQuery(req); 
        while (rs.next()){
            Categorie c2 = new Categorie(); 
            c2.setNom(rs.getString(1));
            c2.setDescription(rs.getString(2));
            c.add(c2); 
        }
        }catch(SQLException ex) {
            Logger.getLogger(offreService.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        return c ; 
}

             public List<String> affichercategorieId(){
                Connection cnx = Connexion.getInstance().getCnx();
                List<String> liste = new ArrayList<>();
                 try {
                
                String req = "SELECT nom FROM categorie";
                Statement st = cnx.createStatement();
                ResultSet rs = st.executeQuery(req);
                while(rs.next()){
                    liste.add(rs.getString(1));
                    
                } 
                return liste;
            } catch (SQLException ex) {
                Logger.getLogger(categorieService.class.getName()).log(Level.SEVERE, null, ex);
            }
            return liste;
    }


public static void verif_view(){
     
            try {
                Connection cnx = Connexion.getInstance().getCnx();
                PreparedStatement st = cnx.prepareStatement("SELECT id FROM views WHERE id_offre  = ? and id_user=?");
                st.setInt(1,ClientitemController.of.getId() );
                st.setInt(2, WelcomeController.v.getId());
                System.out.println("verifview1");
                
                
                ResultSet rs = st.executeQuery();
                System.out.println("verifview2");
                if(!rs.next()){ // mch mawjoud el view
                    PreparedStatement st2= cnx.prepareStatement("insert into views (id_offre,id_user,nom_categorie) values(?,?,?)");
                    st2.setInt(1,ClientitemController.of.getId()  );
                    st2.setInt(2,WelcomeController.v.getId() );
                    st2.setString(3, ClientitemController.of.getCategorie().getNom());
                    st2.executeUpdate();
                    
                    System.out.println("verifview3");
                }
            } catch (SQLException ex) {
                Logger.getLogger(categorieService.class.getName()).log(Level.SEVERE, null, ex);
            }
   
}

  public String categoriePopulaire(){
      String categorie="";     
      try {
                
                //categorieService.verif_view();
                
                PreparedStatement st3 = cnx.prepareStatement("SELECT nom_categorie, COUNT(*) as count  FROM views GROUP BY nom_categorie ORDER BY count DESC LIMIT 1;");
                ResultSet rs3=st3.executeQuery();
                while(rs3.next()){
                    categorie=rs3.getString(1);
                    System.out.println("categorie service : "+categorie);
                }
                
                
                
              
            } catch (SQLException ex) {
                Logger.getLogger(categorieService.class.getName()).log(Level.SEVERE, null, ex);
            }
      
              return categorie;
         
 }
    
    
}
