/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Services;

import Interface.LivraisonInterface;
import Models.Livraison;
import Models.Troc;
import Utilities.Connexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Youssef
 */
public class LivraisonService implements LivraisonInterface {
    
    //var
    Connection cnx = Connexion.getInstance().getCnx();

    @Override
   public void addLivraison(Livraison l) {
       
              Troc t = new Troc();

    String req = "INSERT INTO `livraison`(`id_troc`,`id_livreur`, `date_demande`, `date_livraison`, `etat_livraison`) VALUES (?,?,?,?,?)";
    try {
        PreparedStatement ps = cnx.prepareStatement(req);
        ps.setInt(1, l.getId_troc());
        ps.setInt(2, l.getId_livreur());
        ps.setDate(3, l.getDate_demande());
        ps.setDate(4, l.getDate_livraison());
        ps.setString(5, l.getEtat());


        // Vérifier si id_troc existe dans la table troc
        String selectReq = "SELECT * FROM `troc` WHERE `id_troc` = ?";
        PreparedStatement selectPs = cnx.prepareStatement(selectReq);
        selectPs.setInt(1, l.getId_troc());
        ResultSet rs = selectPs.executeQuery();
        if (!rs.next()) {
            // Si le résultat est vide, le troc n'existe pas, afficher une erreur
            System.err.println("Le troc correspondant à id_troc n'existe pas.");
            return;
        }

        ps.executeUpdate();
        System.out.println("Livraison ajouté avec success !");
    } catch (SQLException ex) {
        Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
    }
}


    @Override
    public List<Livraison> fetchLivraisons() {
List<Livraison> livraisons = new ArrayList<>();
        String request = "SELECT * FROM livraison";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Livraison l = new Livraison();
                Troc t = new Troc();
                l.setId_livraison(rs.getInt("id_livraison"));
                t.setId_troc(rs.getInt("id_troc"));
                l.setId_livreur(rs.getInt("id_livreur"));
                l.setDate_demande(rs.getDate("date_demande"));
                l.setDate_livraison(rs.getDate("date_livraison"));
                l.setEtat(rs.getString("etat_livraison"));
                l.setTroc(t);
                

                
                //
                livraisons.add(l);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return livraisons;    }

    @Override
    public void RemoveLivraison(int l) {
 String req;
        req = "DELETE FROM livraison WHERE id_livraison = '"+l+"'";
        try {
             PreparedStatement ps = cnx.prepareStatement(req);

              ps.executeUpdate(req);

            System.out.println("Livraison supprimé avec success !!");
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }    }

    @Override
    public void modifierLivraison(Livraison l, int x) {
try {
            String req ; 
            req = "UPDATE `livraison` SET `id_livreur`=?,`date_demande`=?,`date_livraison`=?,`etat_livraison`=? WHERE id_livraison='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setInt(1, l.getId_livreur());
            ps.setDate(2, l.getDate_demande());
            ps.setDate(3, l.getDate_livraison());
            ps.setString(4, l.getEtat());

         
            ps.executeUpdate();
            System.out.println("Livraison est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
            }

    @Override
    public List<Livraison> recherche(String etat) {
 List<Livraison> livraisons = new ArrayList<>();
        String request;
       request = "SELECT * FROM livraison WHERE etat_livraison='"+etat+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Livraison l = new Livraison();
                l.setId_livraison(rs.getInt(1));
                l.setId_livreur(rs.getInt("id_livreur"));
                l.setDate_demande(rs.getDate("date_demande"));
                l.setDate_livraison(rs.getDate("date_livraison"));
                l.setEtat(rs.getString("etat_livraison"));
                
                //
                livraisons.add(l);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return livraisons;    }

    @Override
    public List<Livraison> getbyid(int id) {
List<Livraison> livraisons = new ArrayList<>();
        String request;
       request = "SELECT * FROM livraison WHERE id_livraison='"+id+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                Livraison l = new Livraison();
                l.setId_livraison(rs.getInt(1));
                t.setId_troc(rs.getInt("id_troc"));
                l.setId_livreur(rs.getInt("id_livreur"));
                l.setDate_demande(rs.getDate("date_demande"));
                l.setDate_livraison(rs.getDate("date_livraison"));
                l.setEtat(rs.getString("etat_livraison"));
                //
                livraisons.add(l);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return livraisons; 
        }

    @Override
    public List<Livraison> trie() {
List<Livraison> livraisons = new ArrayList<>();
        String request;
       request = "SELECT * FROM livraison ORDER BY id_livraison DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                Livraison l = new Livraison();
                l.setId_livraison(rs.getInt(1));
                t.setId_troc(rs.getInt("id_troc"));
                l.setId_livreur(rs.getInt("id_livreur"));
                l.setDate_demande(rs.getDate("date_demande"));
                l.setDate_livraison(rs.getDate("date_livraison"));
                l.setEtat(rs.getString("etat_livraison"));
                
                //
                livraisons.add(l);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return livraisons;    }

  
    
}
