/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Services;
import Interface.InterfaceCommunaute;
import Models.Communaute;

import Utilities.Connexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;
/**
 *
 * @author Iheb
 */
public class CommunauteServices implements InterfaceCommunaute  {
    Connection cnx = Connexion.getInstance().getCnx();
    private Statement ste;
    @Override
    public void ajouterCommunaute(Communaute c) {
        String req;
        req = "INSERT INTO `communauté`(`Nom`,`Description`, `Type`, `Location`,`Date`) VALUES (?,?,?,?,?)";
        try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, c.getNom());
            ps.setString(2, c.getDescription());
            ps.setString(3, c.getType());
            ps.setString(4, c.getLocation());
            ps.setDate(5, c.getDate());
            ps.executeUpdate();
            System.out.println("Communauté ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(CommunauteServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    @Override
    public List<Communaute> afficherCommunaute() {
        
       List<Communaute> communautes = new ArrayList<>();
        String request = "SELECT * FROM communauté";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Communaute c = new Communaute();
                c.setNom(rs.getString("Nom"));
                c.setDescription(rs.getString("Description"));
                c.setType(rs.getString("Type"));
                c.setLocation(rs.getString("Location"));
                c.setDate(rs.getDate("Date"));
             
                
                //
                communautes.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CommunauteServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return communautes;
        
    }
    @Override
    public List<Communaute> trie() {
        List<Communaute> communautes = new ArrayList<>();
        String request;
       request = "SELECT * FROM communauté ORDER BY Id DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
                        while(rs.next()){
                Communaute c = new Communaute();
                c.setNom(rs.getString("Nom"));
                c.setDescription(rs.getString("Description"));
                c.setType(rs.getString("Type"));
                c.setLocation(rs.getString("Location"));
                c.setDate(rs.getDate("Date"));
                
                //
                communautes.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CommunauteServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return communautes;
    }

    @Override
    public List<Communaute> recherche(String Nom) {
        List<Communaute> communautes = new ArrayList<>();
        String request;
       request = "SELECT * FROM communauté WHERE Nom='"+Nom+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Communaute c = new Communaute();
                c.setNom(rs.getString("Nom"));
                c.setDescription(rs.getString("nom"));
                c.setType(rs.getString("Type"));
                c.setLocation(rs.getString("Location"));
                c.setDate(rs.getDate("Date"));
             
                
                //
                communautes.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CommunauteServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return communautes;
    }
    @Override
     public List<Communaute> getbyid(int Id) {
        List<Communaute> communautes = new ArrayList<>();
        String request;
       request = "SELECT * FROM communauté WHERE Id='"+Id+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
             while(rs.next()){
                Communaute c = new Communaute();
                c.setNom(rs.getString("Nom"));
                c.setDescription(rs.getString("Description"));
                c.setType(rs.getString("Type"));
                c.setLocation(rs.getString("Location"));
                c.setDate(rs.getDate("Date"));
             
                
                //
                communautes.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CommunauteServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return communautes;
    }
    @Override
    public void supprimerCommunaute(int c) {
     String req = "DELETE FROM `communauté` WHERE Id='"+c+"'";
         try {
            ste = cnx.prepareStatement(req);
            ste.executeUpdate(req);
            System.out.println("Communauté est supprime");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void modifierCommunaute(Communaute c,int x) {
       
        try {
            String req ; 
            req = "UPDATE `communauté` SET `Nom`=?,`Description`=?,`Type`=?,`Location`=?,`Date`=? WHERE Id='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, c.getNom());
            ps.setString(2, c.getDescription());
            ps.setString(3, c.getType());
            ps.setString(4, c.getLocation());
            ps.setDate(5, c.getDate());
            ps.executeUpdate();
            System.out.println("Communuté est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
    }

    public void afficherCommunaute(Callback<? extends ListView<?>, ? extends ListCell<?>> cellFactory) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void afficherCommunaute(ListView<?> Affichage) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    



    
    
}
