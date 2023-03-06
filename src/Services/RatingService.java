/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Services;

import Models.Club;
import Models.Communaute;
import Models.Rating;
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
public class RatingService {
     Connection cnx = Connexion.getInstance().getCnx();
    private Statement ste;
    
     public void ajouterRating(Rating c) {
        
        String req;
        req = "INSERT INTO `rating`(`avis`,`rate`,`id_comm`, `id_utilisateur`) VALUES (?,?,?,?)";
        try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, c.getAvis());
             ps.setInt(2, c.getRate());
            ps.setInt(3, c.getId_comm());
            ps.setInt(4, c.getId_utilisateur());

            ps.executeUpdate();
            System.out.println("RATE ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(ClubServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
   
     
     public List<Rating> afficherRating() {
        
       List<Rating> rating = new ArrayList<>();
        String request = "SELECT * FROM rating";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Rating c = new Rating();
                c.setId(rs.getInt("Id"));
                c.setAvis(rs.getString("avis"));
                 c.setRate(rs.getInt("rate"));
                c.setId_comm(rs.getInt("id_comm"));
                c.setId_utilisateur(rs.getInt("id_utilisateur"));
                
             
                
                //
                rating.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CommunauteServices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return rating;
        
    }
    
       public void supprimerCommunaute(int c) {
     String req = "DELETE FROM `rating` WHERE Id='"+c+"'";
         try {
            ste = cnx.prepareStatement(req);
            ste.executeUpdate(req);
            System.out.println("rating est supprime");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }
}
