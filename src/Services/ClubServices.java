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
        Communaute cc = new Communaute();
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
       request = "SELECT * FROM club WHERE Club_name='"+Club_name+"'";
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
            System.out.println("Communauté est supprime");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void modifierClub(Club c,int x) {
       
        try {
            String req ; 
            req = "UPDATE `club` SET `Club_name`=?,`Manager_Club`=?,`Capacity`=?,`Location`=?,`Id_communaute` WHERE Id='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, c.getClub_name());
            ps.setString(2, c.getManager_name());
            ps.setInt(3, c.getCapacity());
            ps.setString(4, c.getLocation());
            ps.setInt(5, c.getId_communaute());
            ps.executeUpdate();
            System.out.println("Communuté est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
    }


    
}
