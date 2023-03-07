/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;


import interfaces.RapportInterface;
import models.Expertise;
import models.Rapport;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import utilities.Connexion;
import java.sql.Connection;
/**
 *
 * @author MSI
 */
public class RapportService implements RapportInterface  {
     Connection cnx = Connexion.getInstance().getCnx();
    ExpertiseService cs = new ExpertiseService(); 
    @Override
    public void ajouterapport(Rapport r,Expertise e ) {
       
     String req;
        req = "INSERT INTO `rapport` (`titre_rapport`, `description_produit`,`date_rapport`,`id_expertise`,`etat_rapport`) VALUES(?,?,?,?,?)";
        try {
            PreparedStatement rs = cnx.prepareStatement(req);
            rs.setString(1, r.getTitre_rapport());
            rs.setString(2, r.getDescription_produit());
          rs.setDate(3, r.getDate_rapport());
            rs.setInt(4,e.getId_expertise());
            rs.setString(5,r.getEtat_rapport());
            // Vérifier si id_troc existe dans la table troc
        String selectReq = "SELECT * FROM expertise WHERE id_expertise = ?";
        PreparedStatement selectPs = cnx.prepareStatement(selectReq);
        selectPs.setInt(1, e.getId_expertise());
        ResultSet rt = selectPs.executeQuery();
        if (!rt.next()) {
            // Si le résultat est vide, le troc n'existe pas, afficher une erreur
            System.err.println("L'expertise correspondant à id_expertise n'existe pas.");
            return;
        }else 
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
                Rapport r = new Rapport();
                Expertise e = new Expertise();
                r.setReference(rs.getInt(1));
                e.setId_expertise(rs.getInt("id_expertise"));
                r.setTitre_rapport(rs.getString("titre_rapport"));
                r.setDescription_produit(rs.getString("description_produit"));
                r.setDate_rapport(rs.getDate("date_rapport"));
                 r.setEtat_rapport(rs.getString("etat_rapport"));
                
                r.setExpertise(e);
                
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
    public void modifierrapport(Rapport r,int x) {
        try {
            String req ; 
            req = "UPDATE `rapport` SET `titre_rapport`=?,`description_produit`=?,`date_rapport`=?,`etat_rapport`=? WHERE reference='"+x+"'";
            PreparedStatement rs = cnx.prepareStatement(req);
            rs.setString(1, r.getTitre_rapport());
            rs.setString(2, r.getDescription_produit());
            rs.setDate(3, (Date)r.getDate_rapport());
            rs.setString(4,r.getEtat_rapport());
         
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
               
                
                //
                personnes.add(r);
            }
        } catch (SQLException ex) {
            Logger.getLogger(RapportService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

    @Override
    public List<Integer> afficherRapportRef() {
           Connection cnx = Connexion.getInstance().getCnx();
        List<Integer> listrapport = new ArrayList<>();    
            try {
                String req = "SELECT reference FROM rapport";
                Statement st = cnx.createStatement();
                ResultSet rs = st.executeQuery(req);
                while(rs.next()){
                    listrapport.add(rs.getInt(1));
                }
            } catch (SQLException ex) {
                Logger.getLogger(RapportService.class.getName()).log(Level.SEVERE, null, ex);
            }
        return listrapport;
    }

    
    public int verification(int idexpert){
         int  a = 0;  
    try {
             
             String req = "SELECT etat_rapport FROM rapport WHERE id_expertise =? AND etat_rapport = 'verifié'";
             PreparedStatement ps = cnx.prepareStatement(req);
             ps.setInt(1,idexpert );
             ResultSet st = ps.executeQuery(); 
             while(st.next()){
                 a++;
             }
         } catch (SQLException ex) {
             Logger.getLogger(RapportService.class.getName()).log(Level.SEVERE, null, ex);
         }
    return a ; 
}
    
   
   
    }


    
    
    

