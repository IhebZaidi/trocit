/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package services;
import interfaces.ClickInterface;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.MaConnexion;
/**
 *
 * @author Root
 */
public class clickService implements ClickInterface {
    Connection cnx = MaConnexion.getInstance().getCnx();

    public clickService() {
    }
    
    @Override
    public void ajouterClick(int id_offre, int id_user) {
        String req = "INSERT INTO `click`(`id_offre`, `id_user`,`click`) VALUES (?,?,?)";
        
        try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setInt(1, id_offre);
            ps.setInt(2, id_user);
            ps.setBoolean(3, true);
            ps.executeUpdate();
            
        } catch (SQLException ex) {
            Logger.getLogger(clickService.class.getName()).log(Level.SEVERE, null, ex);
        }
   
        
    }

    @Override
    public boolean checkClick(int id_offre,int id_user) {
       Boolean a=false; 
        try {
            String req = "select click from `click`  where id_offre=? and id_user=?";
            PreparedStatement ps= cnx.prepareStatement(req);
            ps.setInt(1, id_offre);
            ps.setInt(2, id_user);
            ResultSet st= ps.executeQuery(); 
            while(st.next()){
                a=st.getBoolean(1); 
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(clickService.class.getName()).log(Level.SEVERE, null, ex);
        }
    return a; 
    }

   
}
