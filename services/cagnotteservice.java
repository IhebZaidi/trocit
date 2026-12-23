/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import models.cagnotte;
import utilities.Connexion;

/**
 *
 * @author barranihamza
 */
public class cagnotteservice  {
    
        
    private Statement ste;
    Connection cnx = Connexion.getInstance().getCnx();
       
        public void ajoutmantant(int entier) 
        throws SQLException {
        // Récupération de la valeur existante du champ dans la base de données
        String sql_select = "SELECT somme FROM cagnotte WHERE id = ?";
        PreparedStatement requete_select = cnx.prepareStatement(sql_select);
        requete_select.setString(1, "1");
        ResultSet resultat_select = requete_select.executeQuery();
        
        // Vérification que le résultat contient bien une ligne
        if (resultat_select.next()) {
            // Récupération de la valeur existante
            int valeurExistante = resultat_select.getInt(1);

            // Addition de la nouvelle valeur à la valeur existante
            int valeurAjoutee = valeurExistante + entier;

            // Définition de la requête SQL pour mettre à jour la valeur du champ
            String sql_update = "UPDATE cagnotte SET somme = ? WHERE id = ?";

            // Préparation de la requête
            PreparedStatement requete_update = cnx.prepareStatement(sql_update);

            // Bind des paramètres de la requête
            requete_update.setInt(1, valeurAjoutee);
            requete_update.setString(2, "1");

            // Exécution de la requête
            requete_update.executeUpdate();
            System.out.println("La valeur de la somme a été mise à jour avec succès.");
        } 
    }
        
        public int  calculateSum() throws SQLException {
        
        int sommeValue = 0;
        
        try {
            
            String sql = "SELECT somme FROM cagnotte WHERE id = ?";
            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setInt(1, 1);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                sommeValue = rs.getInt("somme");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } 
        
        return sommeValue;
    }
        
         public List<cagnotte> affichDon() {
        
       List<cagnotte> cagnotte = new ArrayList<>();
        String request = "SELECT * FROM cagnotte";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                cagnotte d = new cagnotte();
                
                d.setSomme(rs.getInt("somme"));
                
                              

                //
                cagnotte.add(d);
            }
        } catch (SQLException ex) {
            Logger.getLogger(cagnotteservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return cagnotte; 
    }
}
