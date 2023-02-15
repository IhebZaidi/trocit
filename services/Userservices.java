/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import intrfaces.Userinterface;
import models.User;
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
import models.Wallet;


/**
 *
 * @author ncib
 */
public class Userservices implements Userinterface {
 //var
   private Statement ste;
   Connection cnx = Connexion.getInstance().getCnx();
    @Override
    public void ajouteruser(User p) {
        String req;
        req = "INSERT INTO `user`(`prenom`, `nom`, `numero`, `email`, `adresse`, `password`, `genre`, `role`) VALUES (?,?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, p.getPrenom());
            ps.setString(2, p.getNom());
            ps.setInt(3, p.getNumero());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getAdresse());
            ps.setString(6, p.getPassword());
            ps.setString(7, p.getGenre());
            ps.setString(8, p.getRole());
          
            
            ps.executeUpdate();
            System.out.println("Personne ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    @Override
    public List<User> afficheruser() {
        
       List<User> personnes = new ArrayList<>();
        String request = "SELECT * FROM user "   ;
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                User p = new User();
                p.setId(rs.getInt(1));
                p.setPrenom(rs.getString("prenom"));
                p.setNom(rs.getString("nom"));
                p.setNumero(rs.getInt("Numero"));
                p.setEmail(rs.getString("email"));
                p.setAdresse(rs.getString("adresse"));
                p.setPassword(rs.getString("password"));
                p.setGenre(rs.getString("genre"));
                p.setRole(rs.getString("role"));
                
                
                //
                personnes.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
        
    }

    @Override
    public void supprimeruser(int p) {
     String req = "DELETE FROM `user` WHERE id='"+p+"'";
         try {
            ste = cnx.prepareStatement(req);
            ste.executeUpdate(req);
            System.out.println("Utlisateur est supprime");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void modifieruser(User p,int x) {
       
        try {
            String req ; 
            req = "UPDATE `user` SET `prenom`=?,`nom`=?,`numero`=?,`email`=?,`adresse`=?,`password`=?,`genre`=?,`role`=? WHERE id='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, p.getPrenom());
            ps.setString(2, p.getNom());
            ps.setInt(3, p.getNumero());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getAdresse());
            ps.setString(6, p.getPassword());
            ps.setString(7, p.getGenre());
            ps.setString(8, p.getRole());
         
            ps.executeUpdate();
            System.out.println("Utlisateur est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
    }

    @Override
    public List<User> trie_user() {
        List<User> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM user ORDER BY id DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                User p = new User();
                p.setId(rs.getInt(1));
                p.setPrenom(rs.getString("prenom"));
                p.setNom(rs.getString("nom"));
                p.setNumero(rs.getInt("Numero"));
                p.setEmail(rs.getString("email"));
                p.setAdresse(rs.getString("adresse"));
                p.setPassword(rs.getString("password"));
                p.setGenre(rs.getString("genre"));
                p.setRole(rs.getString("role"));
                
                //
                personnes.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

    @Override
    public List<User> recherche_user(String nom) {
        List<User> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM user WHERE nom='"+nom+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                User p = new User();
                p.setId(rs.getInt(1));
                p.setPrenom(rs.getString("prenom"));
                p.setNom(rs.getString("nom"));
                p.setNumero(rs.getInt("Numero"));
                p.setEmail(rs.getString("email"));
                p.setAdresse(rs.getString("adresse"));
                p.setPassword(rs.getString("password"));
                p.setGenre(rs.getString("genre"));
                p.setRole(rs.getString("role"));
                
                //
                personnes.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }
   @Override
     public List<User> getbyid_user(int id) {
        List<User> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM user WHERE id='"+id+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                User p = new User();
                p.setId(rs.getInt(1));
                p.setPrenom(rs.getString("prenom"));
                p.setNom(rs.getString("nom"));
                p.setNumero(rs.getInt("Numero"));
                p.setEmail(rs.getString("email"));
                p.setAdresse(rs.getString("adresse"));
                p.setPassword(rs.getString("password"));
                p.setGenre(rs.getString("genre"));
                p.setRole(rs.getString("role"));
                
                //
                personnes.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

    @Override
    public void affecter(User p, Wallet t) {
        try {
            String req ="UPDATE `user` SET `id_wallet`= ? WHERE id = ?";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setInt(1, t.getId_wallet());
            ps.setInt(2, p.getId());
            ps.executeUpdate();
            System.out.println("user updated successfully!");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
    }
    }

    
    
     
     
     

