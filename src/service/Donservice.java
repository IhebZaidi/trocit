/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import interfaces.doninterface;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import models.Don;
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
import java.util.Base64;
import models.association;
/**
 *
 * @author barranihamza
 */
public class Donservice implements doninterface{

    
    private Statement ste;
    Connection cnx = Connexion.getInstance().getCnx();
    
    @Override
    public void ajoutDon(Don d) {
        
        
       String req = "INSERT INTO `don`(`produit`, `image`, `description`, `date`, `jeton` , `nom`,`id_association`) VALUES (?,?,?,?,?,?,?)";
        
        try {
          
            PreparedStatement ps = cnx.prepareStatement(req); 
            ps.setString(1, d.getProduit());
            ps.setString(2, d.getImage());
            ps.setString(3, d.getDescription());
            ps.setDate(4, d.getDate());
            ps.setInt(5, d.getJeton());
            ps.setString(6, d.getNom());
            ps.setInt(7, d.getId_association());
            
            
            
            
        
            ps.executeUpdate();
            System.out.println("Don ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(Donservice.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Don> affichDon() {
        
       List<Don> dons = new ArrayList<>();
        String request = "SELECT * FROM don";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Don d = new Don();
                d.setId_don(rs.getInt("id"));
                d.setProduit(rs.getString("produit"));
                d.setImage(rs.getString("image"));
                d.setDescription(rs.getString("description"));
                d.setJeton(rs.getInt("jeton"));
                d.setNom(rs.getString("nom"));
                d.setDate(rs.getDate("date"));
                d.setId_association(rs.getInt("Id_association"));                

                //
                dons.add(d);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Donservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return dons; 
    }

    @Override
    public List<Don> trie() {
        
        List<Don> dons = new ArrayList<>();
        String request;
       request = "SELECT * FROM don ORDER BY id DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Don d = new Don();
                d.setId_don(rs.getInt(1));
                d.setProduit(rs.getString("produit"));
                d.setNom(rs.getString("nom"));
                d.setImage(rs.getString("image"));
                d.setDescription(rs.getString("description"));
                d.setJeton(rs.getInt("jeton"));
                d.setDate(rs.getDate("date"));
             
               
                
                //
                dons.add(d);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Donservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return dons;
        
    }

    @Override
    public List<Don> recherche(String nom) {
        
         List<Don> dons = new ArrayList<>();
        String request;
       request = "SELECT * FROM don WHERE nom='"+nom+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Don d = new Don();
                d.setId_don(rs.getInt(1));
                d.setProduit(rs.getString("produit"));
                d.setNom(rs.getString("nom"));
                d.setImage(rs.getString("image"));
                d.setDescription(rs.getString("description"));
                d.setJeton(rs.getInt("jeton"));
                d.setDate(rs.getDate("date"));
                
                
                //
                dons.add(d);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Donservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return dons;
    }

    @Override
    public List<Don> getbyid(int id) {
        
        List<Don> dons = new ArrayList<>();
        String request;
       request = "SELECT * FROM don WHERE id_don='"+id+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Don d = new Don();
                d.setId_don(rs.getInt(1));
                d.setProduit(rs.getString("produit"));
                d.setNom(rs.getString("nom"));
                d.setImage(rs.getString("image"));
                d.setDescription(rs.getString("description"));
                d.setJeton(rs.getInt("jeton"));
                d.setDate(rs.getDate("date"));
               
               
                
                //
                dons.add(d);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Donservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return dons;
    }

    @Override
    public void supprimeDon(int x) {
        
        String req = "DELETE FROM `don` WHERE id='"+x+"'";
         try {
            ste = cnx.prepareStatement(req);
            ste.executeUpdate(req);
            System.out.println("Don est supprimee");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void modifierDon(Don d, int x) {
        
        try {
            String req ; 
            req = "UPDATE `don` SET `produit`=?,`nom`=?,`image`=?,`description`=?,`jeton`=?,`date`=?,`id_association`=?  WHERE id='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, d.getProduit());
            ps.setString(2, d.getNom());
            ps.setString(3, d.getImage());
            ps.setString(4, d.getDescription());
            ps.setInt(5, d.getJeton());
            ps.setDate(6, d.getDate());
            ps.setInt(7, d.getId_association());

           

            
            ps.executeUpdate();
            System.out.println("Don est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
    }
    public static String encodeImage(String imagePath) throws IOException {
        File file = new File(imagePath);
        String imageString = Base64.getEncoder().encodeToString(Files.readAllBytes(file.toPath()));
        return imageString;
    }
}
