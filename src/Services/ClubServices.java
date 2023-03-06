/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Services;

import Interface.InterfaceClub;
import Models.Club;
import Models.Communaute;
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
 * @author Iheb
 */
public class ClubServices implements InterfaceClub{
        Connection cnx = Connexion.getInstance().getCnx();
    private Statement ste;
    @Override
    public void ajouterClub(Club c) {
        
        String req;
        req = "INSERT INTO `club`(`Club_name`,`Manager_name`, `Capacity`, `Location`,`Id_communaute`) VALUES (?,?,?,?,?)";
        try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, c.getClub_name());
            ps.setString(2, c.getManager_name());
            ps.setInt(3, c.getCapacity());
            ps.setString(4, c.getLocation());
            ps.setInt(5, c.getId_communaute());
            ps.executeUpdate();
            System.out.println("Club ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(ClubServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    @Override
    public List<Club> afficherClub() {
        
       List<Club> clubs = new ArrayList<>();
        String request = "SELECT * FROM club";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Club c =new Club();
                c.setId(rs.getInt("Id"));
                c.setClub_name(rs.getString("Club_name"));
                c.setManager_name(rs.getString("Manager_name"));
                c.setCapacity(rs.getInt("Capacity"));
                c.setLocation(rs.getString("Location"));
                c.setId_communaute(rs.getInt("Id_communaute"));
             
                
                //
                clubs.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClubServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return clubs;
        
    }
    @Override
    public List<Club> trie() {
        List<Club> clubs = new ArrayList<>();
        String request;
       request = "SELECT * FROM club ORDER BY Id DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
                        while(rs.next()){
                Club c = new Club();
                c.setClub_name(rs.getString("Club_name"));
                c.setManager_name(rs.getString("Manager_name"));
                c.setCapacity(rs.getInt("Capacity"));
                c.setLocation(rs.getString("Location"));
                c.setId_communaute(rs.getInt("Id_communaute"));
                
                //
                clubs.add(c);
                          
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClubServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return clubs;
    }

    @Override
    public List<Club> recherche(String Club_name) {
        List<Club> clubs = new ArrayList<>();
        String request;
       request = "SELECT * FROM communauté WHERE Club_name like '%"+Club_name+"%' or Manager_name like '%"+Club_name+"%' or  Capacity like '%"+Club_name+"%' or Location like '%"+Club_name+"%' or Id_communaute like '%"+Club_name+"%'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Club c = new Club();
                c.setClub_name(rs.getString("Club_name"));
                c.setManager_name(rs.getString("Manager_name"));
                c.setCapacity(rs.getInt("Capacity"));
                c.setLocation(rs.getString("Location"));
                c.setId_communaute(rs.getInt("Id_communaute"));
             
                
                //
                clubs.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClubServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return clubs;
    }
    @Override
     public List<Club> getbyid(int Id) {
        List<Club> clubs = new ArrayList<>();
        String request;
       request = "SELECT * FROM club WHERE Id='"+Id+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Club c = new Club();
                c.setClub_name(rs.getString("Club_name"));
                c.setManager_name(rs.getString("Manager_name"));
                c.setCapacity(rs.getInt("Capacity"));
                c.setLocation(rs.getString("Location"));
                c.setId_communaute(rs.getInt("Id_communaute"));
             
                
                //
                clubs.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClubServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return clubs;
    }
    @Override
    public void supprimerClub(int c) {
     String req = "DELETE FROM `club` WHERE Id='"+c+"'";
         try {
            ste = cnx.prepareStatement(req);
            ste.executeUpdate(req);
            System.out.println("Club est supprime");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void modifierClub(Club c,int x) {
        System.out.println(c.toString());System.out.println(x);
        try {
            String req ; 
            req = "UPDATE `club` SET `Club_name`=?,`Manager_name`=?,`Capacity`=?,`Location`=? WHERE Id='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, c.getClub_name());
            ps.setString(2, c.getManager_name());
            ps.setInt(3, c.getCapacity());
            ps.setString(4, c.getLocation());
          
            ps.executeUpdate();
            System.out.println("Club est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
    }
@Override
    public String Calcul_Comunaute() {
        String livreurAvecPlusGrandNombreDeCommandes = null;
        int plusGrandNombreDeCommandes = 0;
       String request = "SELECT Id_communaute, COUNT(*) AS nombre_de_commuanute FROM club GROUP BY Id_communaute";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
          
            while(rs.next()){
                String commuanute = rs.getString("Id_communaute");
                int commandes = rs.getInt("nombre_de_commuanute");
                if (commandes > plusGrandNombreDeCommandes) {
                 livreurAvecPlusGrandNombreDeCommandes = commuanute;
                 plusGrandNombreDeCommandes = commandes;
    }
                
                //
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClubServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        if (livreurAvecPlusGrandNombreDeCommandes != null) {
        System.out.println(livreurAvecPlusGrandNombreDeCommandes + " a le plus grand nombre de Communaute : " + plusGrandNombreDeCommandes);
    // Ajouter votre code pour attribuer un cadeau ou un badge spécial ici
}
            return livreurAvecPlusGrandNombreDeCommandes + " a le plus grand nombre de Communaute : " + plusGrandNombreDeCommandes ;
    }

    
}
