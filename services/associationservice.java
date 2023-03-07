/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package services;

import interfaces.associationinterface;
import models.association;
import utilities.Connexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;
/**
 *
 * @author barranihamza
 */
public class associationservice implements associationinterface{

    private Statement ste;
    Connection cnx = Connexion.getInstance().getCnx();
    
    @Override
    public void ajoutAssociation(association a) {
        
        String req;
        req = "INSERT INTO `association`(`nom`, `image`, `adresse`, `metier`, `responsable` ) VALUES (?,?,?,?,?)";
        try {
            PreparedStatement as = cnx.prepareStatement(req); 
            as.setString(1, a.getNom());
            as.setString(2, a.getResponsable());
            as.setString(3, a.getMetier());
            as.setString(4, a.getAdresse());
            as.setString(5, a.getImage());
            
          
            
           
            
            
            as.executeUpdate();
            System.out.println("association ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(associationservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    @Override
    public List<association> affichAssociation() {
        
        List<association> associations = new ArrayList<>();
        String request = "SELECT * FROM association";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                association a = new association();
                a.setId(rs.getInt("id"));
                a.setNom(rs.getString("nom"));
                a.setImage(rs.getString("image"));
                a.setAdresse(rs.getString("adresse"));
                a.setMetier(rs.getString("metier"));
                a.setResponsable(rs.getString("responsable"));
               
                //
                associations.add(a);
            }
        } catch (SQLException ex) {
            Logger.getLogger(associationservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return associations;
    }

    @Override
    public List<association> tri() {
        
        List<association> associations = new ArrayList<>();
   
       String request = "SELECT * FROM association ORDER BY id DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                association a = new association();
                a.setId(rs.getInt(1));
                a.setNom(rs.getString("nom"));
                a.setImage(rs.getString("image"));
                a.setAdresse(rs.getString("adresse"));
                a.setMetier(rs.getString("metier"));
                a.setResponsable(rs.getString("responsable"));
               
                
                //
                associations.add(a);
            }
        } catch (SQLException ex) {
            Logger.getLogger(associationservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return associations;
    }

    @Override
    public List<association> recherch(String nom) {
    
        List<association> associations = new ArrayList<>();
   
        String request;
       request = "SELECT * FROM association WHERE nom='"+nom+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                association a = new association();
                a.setNom(rs.getString("nom"));
                a.setImage(rs.getString("image"));
                a.setAdresse(rs.getString("adresse"));
                a.setMetier(rs.getString("metier"));
                a.setResponsable(rs.getString("responsable"));
               
                
                //
                associations.add(a);
            }
        } catch (SQLException ex) {
            Logger.getLogger(associationservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return associations;
    }

    @Override
    public List<association> getid(int id) {
        
      List<association> associations = new ArrayList<>();
        String request;
       request = "SELECT * FROM association WHERE id='"+id+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                association a = new association();
                a.setId(rs.getInt(1));
                a.setNom(rs.getString("nom"));
                a.setImage(rs.getString("image"));
                a.setAdresse(rs.getString("adresse"));
                a.setMetier(rs.getString("metier"));
                a.setResponsable(rs.getString("responsable"));
               
                
                //
                associations.add(a);
            }
        } catch (SQLException ex) {
            Logger.getLogger(associationservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return associations;  
    }

    @Override
    public void supprimeAssociation(int x) {
        
        String req = "DELETE FROM `association` WHERE id='"+x+"'";
         try {
            ste = cnx.prepareStatement(req);
            ste.executeUpdate(req);
            System.out.println("association est supprimee");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void modifierAssociation(association a, int x) {
        
        try {
            String req ; 
            req = "UPDATE `association` SET `nom`=?, `image`=?, `adresse`=?, `metier`=?, `responsable`=?  WHERE id='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, a.getNom());
            ps.setString(2, a.getImage());
            ps.setString(3, a.getAdresse());
            ps.setString(4, a.getMetier());
            ps.setString(5, a.getResponsable());
         
            ps.executeUpdate();
            System.out.println("Association est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
    }

    @Override
    public List<Integer> affichAssociationID() {
  
            Connection cnx = Connexion.getInstance().getCnx();
        List<Integer> listeasso = new ArrayList<>();    
            try {
                String req = "SELECT id FROM association";
                Statement st = cnx.createStatement();
                ResultSet rs = st.executeQuery(req);
                while(rs.next()){
                    listeasso.add(rs.getInt(1));
              }
             
        }
             catch (SQLException ex) {
            Logger.getLogger(associationservice.class.getName()).log(Level.SEVERE, null, ex);
             }
        return listeasso;  
    }
    
    
}

