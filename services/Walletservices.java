/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;
import interfaces.Walletinterface;
import models.Wallet;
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
 * @author ncib
 */
public class Walletservices implements Walletinterface  {
     private Statement ste;
    Connection cnx = Connexion.getInstance().getCnx();

    @Override
    public void ajouterwallet(Wallet w) {
        String req;
        
        req = "INSERT INTO `wallet`(`nb_jeton`, `nb_transaction`, `date_transaction`) VALUES (?,?,?)";
        
        try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setInt(1, w.getNb_jeton());
            ps.setInt(2, w.getNb_transaction());
             ps.setString(3, w.getDate_transaction());
           
            ps.executeUpdate();
            System.out.println("Wallet ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Wallet> afficherWallet() {
       List<Wallet> wallet = new ArrayList<>();
        String request = "SELECT * FROM wallet";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Wallet w = new Wallet();
                w.setId_wallet(rs.getInt(1));
                w.setNb_jeton(rs.getInt("nb_jeton"));
                w.setNb_transaction(rs.getInt("nb_transaction"));
                w.setDate_transaction(rs.getString("date_transaction"));
               
                
                //
                wallet.add(w);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return wallet;
    }
    
    
      @Override
    public void supprimerwallet(int x) {
        String req = "DELETE FROM `wallet` WHERE id_wallet='"+x+"'";
         try {
            ste = cnx.prepareStatement(req);
            ste.executeUpdate(req);
            System.out.println("wallet est supprime");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void modifierwallet(Wallet w, int x) {
        try {
            String req ; 
            req = "UPDATE `wallet` SET `nb_jeton`=? WHERE id_wallet='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setInt(1, w.getNb_jeton());
            //ps.setInt(2, w.getNb_transaction());
            // ps.setString(3, w.getDate_transaction());
         
            ps.executeUpdate();
            System.out.println("wallet est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
    }
    

    @Override
    public List<Wallet> trie_wallet() {
       List<Wallet> wallet = new ArrayList<>();
        String request = "SELECT * FROM wallet ORDER BY nb_jeton DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Wallet w = new Wallet();
                w.setId_wallet(rs.getInt(1));
                w.setNb_jeton(rs.getInt("nb_jeton"));
                w.setNb_transaction(rs.getInt("nb_transaction"));
                w.setDate_transaction(rs.getString("date_transaction"));
               
                
                //
                wallet.add(w);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return wallet;
    }

   //Méthode création User p utilisé lors des méthodes afficher
    private Wallet addwallet(ResultSet rs) {
        Wallet p = new Wallet();
        try {
                p.setId_wallet(rs.getInt(1));
                p.setNb_jeton(rs.getInt(2));
                p.setNb_transaction(rs.getInt(3));
                p.setDate_transaction(rs.getString(4));
        } catch (SQLException ex) {
            Logger.getLogger(Walletservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return p;
    }

    @Override
    public Wallet getbyidwallet(int id) {
        Wallet c = new Wallet();
        String request;
       request = "SELECT * FROM wallet WHERE `id_wallet` =" + id + ";";
       try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while (rs.next()) {
                c = addwallet(rs);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Walletservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return c;
       
    }

    
    
    
    
  
}
