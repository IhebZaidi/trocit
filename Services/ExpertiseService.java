/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Services;

import Interface.ExpertiseInterface;
import Models.Expertise;
import Utilities.Connexion;
import java.sql.Connection;
import java.sql.Date; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/**

/**
 *
 * @author MSI
 */
public class ExpertiseService implements ExpertiseInterface {
    Connection cnx = Connexion.getInstance().getCnx();

    @Override
    public void ajouterexpertise(Expertise e) {
       String req;
        req = "INSERT INTO `expertise`(`description`, `titre`, `date`) VALUES (?,?,?)";
        try {
            PreparedStatement es = cnx.prepareStatement(req);
            es.setString(1, e.getdescription());
         
            es.setString(2, e.gettitre());
           
            es.setDate(3, (Date) e.getdate());
            
           
            es.executeUpdate();
            System.out.println("Expertise ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(ExpertiseService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Expertise> afficherexpertise() {
         
         List<Expertise> personnes = new ArrayList<>();
        String request = "SELECT * FROM expertise";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Expertise e = new Expertise(rs.getInt(1),rs.getString("description"),rs.getString("titre"),rs.getDate("date"));
       
                personnes.add(e);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ExpertiseService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
        
    }


    @Override
    public void supprimerexpertise(int x) {
         String req = "DELETE FROM expertise WHERE id_expertise = '"+x+"'";
        try {
             PreparedStatement ps = cnx.prepareStatement(req);

              ps.executeUpdate(req);

            System.out.println("Expertise supprimé avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(ExpertiseService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void modifierexpertise(Expertise e, int x) {
        
           try {
            String req ; 
            req = "UPDATE `expertise` SET `description`=?,`titre`=?,`date`=? WHERE id_expertise=?";
            PreparedStatement es = cnx.prepareStatement(req);
            es.setString(1, e.getdescription());
            es.setString(2, e.gettitre());
            es.setDate(3, (Date) e.getdate());
           es.setInt(4,x);
           
         
            es.executeUpdate();
            System.out.println("expertise est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
    }

    @Override
    public List<Expertise> recherche(String titre) {
         List<Expertise> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM expertise WHERE titre='"+titre+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet es = st.executeQuery(request);
            while(es.next()){
                Expertise e = new Expertise();
                e.setId_expertise(es.getInt(1));
                e.setdescription(es.getString("description"));
                e.settitre(es.getString("titre"));
                e.setdate( es.getDate("date"));
                
              
                //
                personnes.add(e);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ExpertiseService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
        
        
    }

    @Override
    public List<Expertise> trie() {
         List<Expertise> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM expertise ORDER BY id DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet es = st.executeQuery(request);
            while(es.next()){
                Expertise e = new Expertise();
                e.setId_expertise(es.getInt(1));
                e.setdescription(es.getString("description"));
                e.settitre(es.getString("titre"));
                e.setdate(es.getDate("date"));
                
               
          
                
                //
                personnes.add(e);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ExpertiseService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

    @Override
    public List<Expertise> getbyid(int id) {
        List<Expertise> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM expertise WHERE id='"+id+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet es = st.executeQuery(request);
            while(es.next()){
                Expertise e = new Expertise();
                e.setId_expertise(es.getInt(1));
                e.setdescription(es.getString("description"));
                e.settitre(es.getString("titre"));
                e.setdate(es.getDate("date"));
                
                //
                personnes.add(e);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ExpertiseService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

   
    @Override
    public List<Integer> afficherexpertiseId() {
            Connection cnx = Connexion.getInstance().getCnx();
        List<Integer> listexpertise = new ArrayList<>();    
            try {
                String req = "SELECT id_expertise FROM expertise";
                Statement st = cnx.createStatement();
                ResultSet rs = st.executeQuery(req);
                while(rs.next()){
                    listexpertise.add(rs.getInt(1));
                }
            } catch (SQLException ex) {
                Logger.getLogger(ExpertiseService.class.getName()).log(Level.SEVERE, null, ex);
            }
        return listexpertise;
    }
    
    
    }


   
    
    
    

    
    

   
