/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Services;

import utilities.Connexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import interfaces.TrocInterface;
import Models.Troc;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Properties;


/**
 *
 * @author Youssef
 */
public class TrocService implements TrocInterface {
    
    //var
    Connection cnx = Connexion.getInstance().getCnx();

    @Override
    public void addTroc(Troc t) {
String req;
     req = "INSERT INTO `troc`(`produit1ref`, `produit2ref`, `nom1`, `nom2`, `numtel1`, `numtel2`, `shipping_adress1`, `shipping_adress2`, `description`) VALUES (?,?,?,?,?,?,?,?,?)";
     try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setInt(1, t.getProduit1ref());
            ps.setInt(2, t.getProduit2ref());
            ps.setString(3, t.getNom1());
            ps.setString(4, t.getNom2());
            ps.setInt(5, t.getNumtel1());
            ps.setInt(6, t.getNumtel2());
            ps.setString(7, t.getShipping_adress1());
            ps.setString(8, t.getShipping_adress2());
            ps.setString(9, t.getDescription());

            ps.executeUpdate();
            System.out.println("TROC ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(TrocService.class.getName()).log(Level.SEVERE, null, ex);
        }    }

    @Override
    public List<Troc> fetchTrocs() {
        
        List<Troc> trocs = new ArrayList<>();
        String request = "SELECT * FROM troc";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                t.setId_troc(rs.getInt("id_troc"));
                t.setProduit1ref(rs.getInt("produit1ref"));
                t.setProduit2ref(rs.getInt("produit2ref"));
                t.setNom1(rs.getString("nom1"));
                t.setNom2(rs.getString("nom2"));
                t.setNumtel1(rs.getInt("numtel1"));
                t.setNumtel2(rs.getInt("numtel2"));
                t.setShipping_adress1(rs.getString("shipping_adress1"));
                t.setShipping_adress2(rs.getString("shipping_adress2"));
                t.setDescription(rs.getString("description"));

                
                //
                trocs.add(t);
            }
        } catch (SQLException ex) {
            Logger.getLogger(TrocService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return trocs;
        
    }

    @Override
    public void RemoveTroc(int t) {
       
        String req;
        req = "DELETE FROM troc WHERE id_troc = '"+t+"'";
        try {
             PreparedStatement ps = cnx.prepareStatement(req);

              ps.executeUpdate(req);

            System.out.println("Personne supprimé avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(TrocService.class.getName()).log(Level.SEVERE, null, ex);
        }
      
    }

    @Override
    public void modifierTroc(Troc t, int x) {
        
        try {
            String req ; 
            req = "UPDATE `troc` SET `produit1ref`=?,`produit2ref`=?,`numtel1`=?,`numtel2`=?,`nom1`=?,`nom2`=?,`shipping_adress1`=?,`shipping_adress2`=?,`description`=? WHERE id_troc='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setInt(1, t.getProduit1ref());
            ps.setInt(2, t.getProduit2ref());
            ps.setInt(3, t.getNumtel1());
            ps.setInt(4, t.getNumtel2());
            ps.setString(5, t.getNom1());
            ps.setString(6, t.getNom2());
            ps.setString(7, t.getShipping_adress1());
            ps.setString(8, t.getShipping_adress2());
            ps.setString(9, t.getDescription());

         
            ps.executeUpdate();
            System.out.println("Troc est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
        
    }

    @Override
    public List<Troc> recherche(String nom) {
 List<Troc> trocs = new ArrayList<>();
        String request;
       request = "SELECT * FROM troc WHERE nom1='"+nom+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                t.setId_troc(rs.getInt(1));
                t.setProduit1ref(rs.getInt("produit1ref"));
                t.setProduit2ref(rs.getInt("produit2ref"));
                t.setNumtel1(rs.getInt("numtel1"));
                t.setNumtel2(rs.getInt("numtel2"));
                t.setNom1(rs.getString("nom1"));
                t.setNom2(rs.getString("nom2"));
                t.setShipping_adress1(rs.getString("shipping_adress1"));
                t.setShipping_adress2(rs.getString("shipping_adress2"));
                t.setDescription(rs.getString("description"));

                
                //
                trocs.add(t);
            }
        } catch (SQLException ex) {
            Logger.getLogger(TrocService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return trocs;
    }

    @Override
    public List<Troc> getbyid(int id) {
List<Troc> trocs = new ArrayList<>();
        String request;
       request = "SELECT * FROM troc WHERE id_troc='"+id+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                t.setId_troc(rs.getInt(1));
                t.setProduit1ref(rs.getInt("produit1ref"));
                t.setProduit2ref(rs.getInt("produit2ref"));
                t.setNumtel1(rs.getInt("numtel1"));
                t.setNumtel2(rs.getInt("numtel2"));
                t.setNom1(rs.getString("nom1"));
                t.setNom2(rs.getString("nom2"));
                t.setShipping_adress1(rs.getString("shipping_adress1"));
                t.setShipping_adress2(rs.getString("shipping_adress2"));
                t.setDescription(rs.getString("description"));

                //
                trocs.add(t);
            }
        } catch (SQLException ex) {
            Logger.getLogger(TrocService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return trocs; 
    }

    @Override
    public List<Troc> trie() {
 List<Troc> trocs = new ArrayList<>();
        String request;
       request = "SELECT * FROM troc ORDER BY id_troc DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                t.setId_troc(rs.getInt(1));
                t.setProduit1ref(rs.getInt("produit1ref"));
                t.setProduit2ref(rs.getInt("produit2ref"));
                t.setNumtel1(rs.getInt("numtel1"));
                t.setNumtel2(rs.getInt("numtel2"));
                t.setNom1(rs.getString("nom1"));
                t.setNom2(rs.getString("nom2"));
                t.setShipping_adress1(rs.getString("shipping_adress1"));
                t.setShipping_adress2(rs.getString("shipping_adress2"));
                t.setDescription(rs.getString("description"));

                
                //
                trocs.add(t);
            }
        } catch (SQLException ex) {
            Logger.getLogger(TrocService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return trocs;
    }

    @Override
    public List<Troc> refreshTroc() {
        
        List<Troc> trocs = new ArrayList<>();
        String request;
       request = "SELECT * FROM troc";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                t.setId_troc(rs.getInt(1));
                t.setProduit1ref(rs.getInt("produit1ref"));
                t.setProduit2ref(rs.getInt("produit2ref"));
                t.setNumtel1(rs.getInt("numtel1"));
                t.setNumtel2(rs.getInt("numtel2"));
                t.setNom1(rs.getString("nom1"));
                t.setNom2(rs.getString("nom2"));
                t.setShipping_adress1(rs.getString("shipping_adress1"));
                t.setShipping_adress2(rs.getString("shipping_adress2"));
                t.setDescription(rs.getString("description"));

                
                //
                trocs.add(t);
            }
        } catch (SQLException ex) {
            Logger.getLogger(TrocService.class.getName()).log(Level.SEVERE, null, ex);
            
        }
              return trocs;

    }
    
    public List<Troc> fetchTrocsParUser(int x) {
        
        List<Troc> trocs = new ArrayList<>();
        String request = "SELECT * FROM troc WHERE numtel2='"+x+"' OR numtel1='"+x+"' ";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                t.setId_troc(rs.getInt("id_troc"));
                t.setProduit1ref(rs.getInt("produit1ref"));
                t.setProduit2ref(rs.getInt("produit2ref"));
                t.setNom1(rs.getString("nom1"));
                t.setNom2(rs.getString("nom2"));
                t.setNumtel1(rs.getInt("numtel1"));
                t.setNumtel2(rs.getInt("numtel2"));
                t.setShipping_adress1(rs.getString("shipping_adress1"));
                t.setShipping_adress2(rs.getString("shipping_adress2"));
                t.setDescription(rs.getString("description"));

                
                //
                trocs.add(t);
            }
        } catch (SQLException ex) {
            Logger.getLogger(TrocService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return trocs;
        
    }
    
   
    
    

    
    }
    
   
