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
import models.famille;
import utilities.Connexion;

/**
 *
 * @author barranihamza
 */
public class familleservice {
    
    private Statement ste;
    Connection cnx = Connexion.getInstance().getCnx();
    
    public void ajoutfamille(famille f) {
        
        
       String req = "INSERT INTO `famille`(`nbr_pers`, `trv_pers`, `adresse`, `montant`) VALUES (?,?,?,?)";
        
        try {
          
            PreparedStatement ps = cnx.prepareStatement(req); 
            ps.setInt(1, f.getNbr_pers());
            ps.setInt(2, f.getNbr_trv());
            ps.setInt(4, f.getMontant());
            ps.setString(3, f.getAddresse());
            
        
            ps.executeUpdate();
            System.out.println("famille ajouté avec success via prepared Statement!!!");
        } catch (SQLException ex) {
            Logger.getLogger(familleservice.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
   public int calculerPriorite( int idFamille) throws SQLException {
       
    String sql = "SELECT trv_pers, nbr_pers FROM famille WHERE id = ?";
    try (PreparedStatement stmt = cnx.prepareStatement(sql)) {
        stmt.setInt(1, idFamille);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                int trvPers = rs.getInt("trv_pers");
                int nbrPers = rs.getInt("nbr_pers");
                double quotient = (double) trvPers / nbrPers;
                if (quotient < 0.5) {
                    return 3;
                } else if(quotient == 0.5) {
                    return 2;
                }
                else {
                    return 1;
  
                }
            } else {
                throw new SQLException("Aucune famille trouvée avec l'ID : " + idFamille);
            }
        }
    }
    
}
   
   
           
            
               
               


  
  // Cette fonction applique une fonction sur un constructeur après le get by l'ID d'une classe A dans un tableau SQL
  public int  split(int id) throws SQLException {
    
      // Préparer une requête SQL pour obtenir une instance de MyClassA par son ID
      String sql_select = "SELECT somme FROM cagnotte WHERE id = ?";
      PreparedStatement requete_select = cnx.prepareStatement(sql_select);
      requete_select.setString(1, "1");
      ResultSet resultat_select = requete_select.executeQuery();
      
      
      
      
      
      
      
      String sql = "SELECT * FROM famille WHERE id = ?";
      PreparedStatement ps = cnx.prepareStatement(sql);
      ps.setInt(1, id);
      
      // Exécuter la requête SQL et obtenir un ResultSet
      ResultSet rs = ps.executeQuery();
     
      // Vérifier si une instance de MyClassA a été trouvée
      int valeurExistante = resultat_select.getInt(1);
      if (!rs.next()) {
        throw new SQLException("MyClassA not found for ID: " + id);
      }
      
      // Créer une instance de MyClassA à partir des valeurs du ResultSet
      
      famille f = new famille(rs.getInt("nbr_pers"), rs.getInt("trv_pers"));
      familleservice fs = new familleservice();
      // Appliquer une fonction sur l'instance de MyClassA
      int w=fs.calculerPriorite(id);
       
      // Retourner l'instance de MyClassA
        return w*valeurExistante;
      
      
    
      
       
      }
  
    public  int getTotalID() throws SQLException {
        
        int totalID = 0;
        
        try {
           
            
            String sql = "SELECT COUNT(id) AS total FROM famille";
            PreparedStatement stmt = cnx.prepareStatement(sql);           
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                totalID = rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } 
        
        return totalID;
    }
    
    public List<famille> affichDon() {
        
       List<famille> famille = new ArrayList<>();
        String request = "SELECT * FROM famille";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                famille d = new famille();
                d.setId(rs.getInt("id"));
                d.setNbr_pers(rs.getInt("nbr_pers"));
                d.setNbr_trv(rs.getInt("trv_pers"));
                d.setAddresse(rs.getString("adresse"));
                d.setMontant(rs.getInt("montant"));
                              

                //
                famille.add(d);
            }
        } catch (SQLException ex) {
            Logger.getLogger(familleservice.class.getName()).log(Level.SEVERE, null, ex);
        }
        return famille; 
    }
    
}

    
    

    
    
    
  


            


        
            
            


    
    
  

