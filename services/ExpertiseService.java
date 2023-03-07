/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import interfaces.ExpertiseInterface;
import models.Expertise;
import utilities.Connexion;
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
import models.Offre;
/**

/**
 *
 * @author MSI
 */
public class ExpertiseService implements ExpertiseInterface {
    Connection cnx = Connexion.getInstance().getCnx();
    offreService cs = new offreService(); 
    @Override
    public void ajouterexpertise(Expertise e,Offre o) {
       String req;
        req = "INSERT INTO `expertise`(`description`, `titre`, `date` ,`id_offre`) VALUES (?,?,?,?)";
        try {
            PreparedStatement es = cnx.prepareStatement(req);
            es.setString(1, e.getdescription());
         
            es.setString(2, e.gettitre());
           
            es.setDate(3, (Date) e.getdate());
             es.setInt(4, e.getOffre().getId());
           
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
        //        Expertise e = new Expertise(rs.getInt(1),rs.getString("description"),rs.getString("titre"),rs.getDate("date"),rs.o);
       
               // personnes.add(e);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ExpertiseService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
        
    }


    @Override
    public void supprimerexpertise(int id_expertise) {
         Connection cnx = Connexion.getInstance().getCnx(); 
        String req = "DELETE FROM `expertise` WHERE `id_expertise` = ?;"; 
        PreparedStatement ps; 
        try {
            ps = cnx.prepareStatement(req);
            ps.setInt(1, id_expertise);
            ps.executeUpdate();
            System.out.println("expertise a été supprimer avec succes ");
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
    
    
   
    private Expertise ajouterexpertise1(ResultSet rs) {
        Expertise e = new Expertise();
            try {
           
            e.setId_expertise(rs.getInt(1));
            e.setdescription(rs.getString(2));
            e.settitre(rs.getString(3));
            e.setdate(rs.getDate(4));
            e.setOffre(cs.OffreGetById(rs.getInt(5)));
           
        } catch (SQLException ex) {
            Logger.getLogger(offreService.class.getName()).log(Level.SEVERE, null, ex);
        }
            return e ; 
    }


    public List<Expertise> afficherexpertise1() {
      List<Expertise> o = new ArrayList<>();
        try {
            
            String req = "SELECT * FROM expertise";
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(req);

                         
                
              
          //  String req2="SELECT `nom` from categorie where nom=?";
            while (rs.next()) {                
                Expertise o1  = new Expertise();
               // Categorie c = new Categorie();   
              
              /*  o1.setId(rs.getInt(1));
                o1.setTitre(rs.getString(2));
                o1.setType(rs.getString(3));
                o1.setDescription(rs.getString(4));
                o1.setDate(rs.getDate(5));*/
             //   o1.getCategorie().setNom(rs.getString(6));
               o1= ajouterexpertise1(rs); 
                o.add(o1);

            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        

        
        return o;
    }
    
    
     public Expertise ExpertiseGetById(int id){
            Expertise o = new Expertise();      
            try {
                
                 String req="SELECT * FROM expertise where id=?";
                PreparedStatement ps = cnx.prepareStatement(req); 
                ps.setInt(1, id);
                ResultSet rs=ps.executeQuery();
                while(rs.next()){
                    o= ajouterexpertise1(rs);
                    
                } 
            } catch (SQLException ex) {
                Logger.getLogger(categorieService.class.getName()).log(Level.SEVERE, null, ex);
                
            }
              return o ;
        }
    
    
    
    
    }


   
    
    
    

    
    

   
