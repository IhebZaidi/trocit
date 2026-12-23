/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Services;

import interfaces.LivraisonInterface;
import Models.Livraison;
import Models.Troc;
import utilities.Connexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Youssef
 */
public class LivraisonService implements LivraisonInterface {
    
    //var
    Connection cnx = Connexion.getInstance().getCnx();

    @Override
   public void addLivraison(Livraison l) {
       
              Troc t = new Troc();

    String req = "INSERT INTO `livraison`(`id_troc`,`id_livreur`, `date_demande`, `date_livraison`, `etat_livraison`) VALUES (?,?,?,?,?)";
    try {
        PreparedStatement ps = cnx.prepareStatement(req);
        ps.setInt(1, l.getId_troc());
        ps.setInt(2, l.getId_livreur());
        ps.setDate(3, l.getDate_demande());
        ps.setDate(4, l.getDate_livraison());
        ps.setString(5, l.getEtat());


        // Vérifier si id_troc existe dans la table troc
        String selectReq = "SELECT * FROM `troc` WHERE `id_troc` = ?";
        PreparedStatement selectPs = cnx.prepareStatement(selectReq);
        selectPs.setInt(1, l.getId_troc());
        ResultSet rs = selectPs.executeQuery();
        if (!rs.next()) {
            // Si le résultat est vide, le troc n'existe pas, afficher une erreur
            System.err.println("Le troc correspondant à id_troc n'existe pas.");
            return;
        }

        ps.executeUpdate();
        System.out.println("Livraison ajouté avec success !");
    } catch (SQLException ex) {
        Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
    }
}


    @Override
    public List<Livraison> fetchLivraisons() {
List<Livraison> livraisons = new ArrayList<>();
        String request = "SELECT * FROM livraison";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Livraison l = new Livraison();
                Troc t = new Troc();
                l.setId_livraison(rs.getInt("id_livraison"));
                l.setId_troc(rs.getInt("id_troc"));
                l.setId_livreur(rs.getInt("id_livreur"));
                l.setDate_demande(rs.getDate("date_demande"));
                l.setDate_livraison(rs.getDate("date_livraison"));
                l.setEtat(rs.getString("etat_livraison"));
                l.setTroc(t);
                

                
                //
                livraisons.add(l);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return livraisons;    }

    @Override
    public void RemoveLivraison(int l) {
 String req;
        req = "DELETE FROM livraison WHERE id_livraison = '"+l+"'";
        try {
             PreparedStatement ps = cnx.prepareStatement(req);

              ps.executeUpdate(req);

            System.out.println("Livraison supprimé avec success !!");
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }    }

    @Override
    public void modifierLivraison(Livraison l, int x) {
try {
            String req ; 
            req = "UPDATE `livraison` SET `id_livreur`=?,`date_demande`=?,`date_livraison`=?,`etat_livraison`=? WHERE id_livraison='"+x+"'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setInt(1, l.getId_livreur());
            ps.setDate(2, l.getDate_demande());
            ps.setDate(3, l.getDate_livraison());
            ps.setString(4, l.getEtat());

         
            ps.executeUpdate();
            System.out.println("Livraison est modifié");
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
    }
            }

    @Override
    public List<Livraison> recherche(String etat) {
 List<Livraison> livraisons = new ArrayList<>();
        String request;
       request = "SELECT * FROM livraison WHERE etat_livraison='"+etat+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Livraison l = new Livraison();
                l.setId_livraison(rs.getInt(1));
                l.setId_livreur(rs.getInt("id_livreur"));
                l.setDate_demande(rs.getDate("date_demande"));
                l.setDate_livraison(rs.getDate("date_livraison"));
                l.setEtat(rs.getString("etat_livraison"));
                
                //
                livraisons.add(l);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return livraisons;    }

    @Override
    public List<Livraison> getbyid(int id) {
List<Livraison> livraisons = new ArrayList<>();
        String request;
       request = "SELECT * FROM livraison WHERE id_livraison='"+id+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                Livraison l = new Livraison();
                l.setId_livraison(rs.getInt(1));
                t.setId_troc(rs.getInt("id_troc"));
                l.setId_livreur(rs.getInt("id_livreur"));
                l.setDate_demande(rs.getDate("date_demande"));
                l.setDate_livraison(rs.getDate("date_livraison"));
                l.setEtat(rs.getString("etat_livraison"));
                //
                livraisons.add(l);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return livraisons; 
        }

    @Override
    public List<Livraison> trie() {
List<Livraison> livraisons = new ArrayList<>();
        String request;
       request = "SELECT * FROM livraison ORDER BY id_livraison DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Troc t = new Troc();
                Livraison l = new Livraison();
                l.setId_livraison(rs.getInt(1));
                t.setId_troc(rs.getInt("id_troc"));
                l.setId_livreur(rs.getInt("id_livreur"));
                l.setDate_demande(rs.getDate("date_demande"));
                l.setDate_livraison(rs.getDate("date_livraison"));
                l.setEtat(rs.getString("etat_livraison"));
                
                //
                livraisons.add(l);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return livraisons;

    }
    
    @Override
    public List<Livraison> refreshLivraison() {
        
        List<Livraison> livraisons = new ArrayList<>();
       String request = "SELECT * FROM livraison";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                Livraison l = new Livraison();
                Troc t = new Troc();
                l.setId_livraison(rs.getInt("id_livraison"));
                t.setId_troc(rs.getInt("id_troc"));
                l.setId_livreur(rs.getInt("id_livreur"));
                l.setDate_demande(rs.getDate("date_demande"));
                l.setDate_livraison(rs.getDate("date_livraison"));
                l.setEtat(rs.getString("etat_livraison"));
                l.setTroc(t);
                
                //
                livraisons.add(l);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        return livraisons;    }
            
    
    
    
       public static void email() {
        String to = "user@example.com";// Adresse email du destinataire
        String from = System.getenv("TROCIT_MAIL_USER");// Adresse email de l'expéditeur
        String password = System.getenv("TROCIT_MAIL_PASSWORD");// Mot de passe de l'expéditeur

        // Configuration de la propriété système pour l'envoi d'un e-mail via le serveur SMTP d'Outlook
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.office365.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
       
      
        


        // Création d'une session pour l'authentification de l'expéditeur
       /* Session session = Session.getDefaultInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        try {
            // Création d'un objet Message pour composer l'e-mail
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject("Test d'envoi de mail avec JavaMail");
            message.setText("Bonjour, ceci est un test d'envoi de mail en utilisant JavaMail.");

            // Envoi du message
            Transport.send(message);

            System.out.println("Le message a été envoyé avec succès.");

        } catch (MessagingException e) {
            System.out.println("Error sending email: " + e.getMessage());
        }
*/
    }

    @Override
    public String Calcul_Livreur() {
        String livreurAvecPlusGrandNombreDeCommandes = null;
        int plusGrandNombreDeCommandes = 0;
       String request = "SELECT id_livreur, COUNT(*) AS nombre_de_commandes FROM livraison GROUP BY id_livreur";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
          
            while(rs.next()){
                String livreur = rs.getString("id_livreur");
                int commandes = rs.getInt("nombre_de_commandes");
                if (commandes > plusGrandNombreDeCommandes) {
                 livreurAvecPlusGrandNombreDeCommandes = livreur;
                 plusGrandNombreDeCommandes = commandes;
    }
                
                //
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        if (livreurAvecPlusGrandNombreDeCommandes != null) {
        System.out.println(livreurAvecPlusGrandNombreDeCommandes + " a le plus grand nombre de commandes : " + plusGrandNombreDeCommandes);
    // Ajouter votre code pour attribuer un cadeau ou un badge spécial ici
}
        return livreurAvecPlusGrandNombreDeCommandes;
        
        
        
        
    }
    
    public int Calcul_Livreur2() {
        String livreurAvecPlusGrandNombreDeCommandes = null;
        int plusGrandNombreDeCommandes = 0;
       String request = "SELECT id_livreur, COUNT(*) AS nombre_de_commandes FROM livraison GROUP BY id_livreur";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
          
            while(rs.next()){
                String livreur = rs.getString("id_livreur");
                int commandes = rs.getInt("nombre_de_commandes");
                if (commandes > plusGrandNombreDeCommandes) {
                 livreurAvecPlusGrandNombreDeCommandes = livreur;
                 plusGrandNombreDeCommandes = commandes;
    }
                
                //
            }
        } catch (SQLException ex) {
            Logger.getLogger(LivraisonService.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        if (livreurAvecPlusGrandNombreDeCommandes != null) {
        System.out.println(livreurAvecPlusGrandNombreDeCommandes + " a le plus grand nombre de commandes : " + plusGrandNombreDeCommandes);
    // Ajouter votre code pour attribuer un cadeau ou un badge spécial ici
}
        return plusGrandNombreDeCommandes; }
    
}





    

  
    



