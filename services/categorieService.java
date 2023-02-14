/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;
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
import util.MaConnexion;
/**
 *
 * @author Root
 */
public class categorieService implements CategorieInterface {
        Connection cnx = MaConnexion.getInstance().getCnx(); 

    public categorieService() {
    }

    @Override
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

    @Override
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

    @Override
    public void modifierCategorie(String nom, String descriptionValeur) {
        Connection cnx = MaConnexion.getInstance().getCnx(); 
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

    @Override
    public void supprimerCategorie(String nom) {
        Connection cnx = MaConnexion.getInstance().getCnx(); 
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
    

        @Override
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
    }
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

  
    
}
