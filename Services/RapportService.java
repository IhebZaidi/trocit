/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Services;


import Interface.RapportInterface;
import Models.Rapport;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import Utilities.Connexion;
import java.sql.Connection;
/**
 *
 * @author MSI
 */
public class RapportService implements RapportInterface  {
     Connection cnx = Connexion.getInstance().getCnx();

    @Override
    public void ajouterapport(Rapport r) {
       
  String req;
        req = "INSERT INTO `rapport`(`titre_rapport`, `description_produit`,`date_rapport`, `image`) VALUES (?,?,?,?)";
        try {
            PreparedStatement rs = cnx.prepareStatement(req);
            rs.setString(1, r.getTitre_rapport());
            rs.setString(2, r.getDescription_produit());
            rs.setDate(3, (Date) r.getDate_rapport());
            rs.setString(4, r.getImage());
            
           
            rs.executeUpdate();
            System.out.println("Rapport ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(RapportService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }


    @Override
    public List<Rapport> afficherrapport() {
        List<Rapport> personnes = new ArrayList<>();
        String request = "SELECT * FROM rapport";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Rapport r = new Rapport(rs.getInt(1),rs.getString("titre_rapport"),rs.getString("description_produit"),rs.getDate("date_rapport"),rs.getString("image"));
       
                personnes.add(r);
            }
        } catch (SQLException ex) {
            Logger.getLogger(RapportService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

    @Override
    public void supprimerrapport(int y) {
        String req = "DELETE FROM rapport WHERE reference = '"+y+"'";
        try {
             PreparedStatement ps = cnx.prepareStatement(req);

              ps.executeUpdate(req);

            System.out.println("Rapport supprimé avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(RapportService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void modifierrapport(Rapport r, int y) {
        try {
            String req ; 
            req = "UPDATE `rapport` SET `titre_rapport`=?,`description_produit`=?,`date_rapport`=?,`image`=? WHERE refernence='"+y+"'";
            PreparedStatement rs = cnx.prepareStatement(req);
            rs.setString(1, r.getTitre_rapport());
            rs.setString(2, r.getDescription_produit());
            rs.setDate(3, (Date)r.getDate_rapport());
            rs.setString(4,  r.getImage());
           
           
         
            rs.executeUpdate();
            System.out.println("Rapport est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
    }

    @Override
    public List<Rapport> recherche(String Titre_rapport) {
          List<Rapport> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM rapport WHERE titre_rapport='"+Titre_rapport+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Rapport r = new Rapport();
                r.setReference(rs.getInt(1));
                r.setTitre_rapport(rs.getString("titre"));
                r.setDescription_produit(rs.getString("description"));
               r.setDate_rapport( rs.getDate("date_rapport"));
                r.setImage( rs.getString("image"));
                
              
                //
                personnes.add(r);
            }
        } catch (SQLException ex) {
            Logger.getLogger(RapportService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

    @Override
    public List<Rapport> trie() {
         List<Rapport> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM rapport ORDER BY reference DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Rapport r = new Rapport();
               r.setReference(rs.getInt(1));
               r.setTitre_rapport(rs.getString("titre"));
               r.setDescription_produit(rs.getString("description"));
               r.setDate_rapport( rs.getDate("date_rapport"));
               r.setImage( rs.getString("image"));
               
          
                
                //
                personnes.add(r);
            }
        } catch (SQLException ex) {
            Logger.getLogger(RapportService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

    @Override
    public List<Rapport> getbyid(int reference) {
         List<Rapport> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM rapport WHERE reference='"+reference+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Rapport r = new Rapport();
                r.setReference(rs.getInt(1));
               r.setTitre_rapport(rs.getString("titre"));
               r.setDescription_produit(rs.getString("description"));
               r.setDate_rapport( rs.getDate("date_rapport"));
               r.setImage( rs.getString("image"));
                //
                personnes.add(r);
            }
        } catch (SQLException ex) {
            Logger.getLogger(RapportService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }
    }


    
    
    

