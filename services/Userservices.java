/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import com.twilio.Twilio;
import com.twilio.type.PhoneNumber;
import interfaces.Userinterface;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import models.User;
import utilities.Connexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Random;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import models.Wallet;




/**
 *
 * @author ncib
 */
public class Userservices implements Userinterface {
    //var

    private Statement ste;
    Connection cnx = Connexion.getInstance().getCnx();
    Walletservices ws = new Walletservices();

    @Override
    public void ajouteruser(User p) {
        
        String mdp= EncryptMdp(p.getPassword());
        String req = "INSERT INTO `user`(`prenom`, `nom`, `numero`, `email`, `adresse`, `password`, `genre`, `role` ,`id_wallet`) VALUES (?,?,?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, p.getPrenom());
            ps.setString(2, p.getNom());
            ps.setInt(3, p.getNumero());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getAdresse());
            ps.setString(6,mdp);
            ps.setString(7, p.getGenre());
            ps.setString(8, p.getRole());
            ps.setInt(9, p.getWallet().getId_wallet());

            ps.executeUpdate();
            System.out.println("User ajouté avec success !");
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<User> afficheruser() {

        List<User> personnes = new ArrayList<>();
        String request = "SELECT * FROM user ";

        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while (rs.next()) {
                User c = adduser(rs);
                //
                personnes.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;

    }

    @Override
    public void supprimeruser(int p) {
        String req = "DELETE FROM `user` WHERE id='" + p + "'";
        try {
            ste = cnx.prepareStatement(req);
            ste.executeUpdate(req);
            System.out.println("Utlisateur est supprime");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void modifieruser(User p, int x) {

        try {
            String req;
            req = "UPDATE `user` SET `prenom`=?,`nom`=?,`numero`=?,`email`=?,`adresse`=?,`password`=?,`genre`=?,`role`=?, `id_wallet`=?  WHERE id='" + x + "'";
            PreparedStatement ps = cnx.prepareStatement(req);
            ps.setString(1, p.getPrenom());
            ps.setString(2, p.getNom());
            ps.setInt(3, p.getNumero());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getAdresse());
            ps.setString(6, p.getPassword());
            ps.setString(7, p.getGenre());
            ps.setString(8, p.getRole());
            ps.setInt(9, p.getWallet().getId_wallet());

            ps.executeUpdate();
            System.out.println("Utlisateur est modifié");
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

    }

    @Override
    public List<User> trie_user() {
        List<User> personnes = new ArrayList<>();
        String request;
        request = "SELECT * FROM user ORDER BY id DESC";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while (rs.next()) {
                User p = new User();
                p.setId(rs.getInt(1));
                p.setPrenom(rs.getString("prenom"));
                p.setNom(rs.getString("nom"));
                p.setNumero(rs.getInt("Numero"));
                p.setEmail(rs.getString("email"));
                p.setAdresse(rs.getString("adresse"));
                p.setPassword(rs.getString("password"));
                p.setGenre(rs.getString("genre"));
                p.setRole(rs.getString("role"));

                //
                personnes.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

    
    @Override
    public List<User> recherche_user(String nom) {
        List<User> personnes = new ArrayList<>();
        String request;
       request = "SELECT * FROM user WHERE nom='"+nom+"'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while(rs.next()){
                User p = new User();
                p.setId(rs.getInt(1));
                p.setPrenom(rs.getString("prenom"));
                p.setNom(rs.getString("nom"));
                p.setNumero(rs.getInt("Numero"));
                p.setEmail(rs.getString("email"));
                p.setAdresse(rs.getString("adresse"));
                p.setPassword(rs.getString("password"));
                p.setGenre(rs.getString("genre"));
                p.setRole(rs.getString("role"));
                
                //
                personnes.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return personnes;
    }

    //Méthode création User p utilisé lors des méthodes afficher
    private User adduser(ResultSet rs) {
        User p = new User();
        try {
            p.setId(rs.getInt(1));
            p.setPrenom(rs.getString(2));
            p.setNom(rs.getString(3));
            p.setNumero(rs.getInt(4));
            p.setEmail(rs.getString(5));
            p.setAdresse(rs.getString(6));
            p.setPassword(rs.getString(7));
            p.setGenre(rs.getString(8));
            p.setRole(rs.getString(9));
            p.setWallet(ws.getbyidwallet(rs.getInt(10)));
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return p;
    }

    @Override
    public User getbyid_user(int id) {
        User c = new User();
        String request;
        request = "SELECT * FROM user WHERE `id` =" + id + ";";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while (rs.next()) {
                c = adduser(rs);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return c;
    }

    @Override
    public int Login(String email, String password) {
        String mdp_enc =  EncryptMdp(password) ;
        
        int id;
        String req = "SELECT * FROM user WHERE email ='" + email + "'AND password ='" + mdp_enc + "' AND role='admin'";
        try {
            ste = cnx.createStatement();
            // ResultSet rs = st.executeQuery(request);
            ResultSet rs = ste.executeQuery(req);
            rs.next();
            id = rs.getInt(1);

            System.out.println(id);
            return id;
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
            //  System.out.println("l'utilisateur n'existe pas "); 
            return -1;
        }

    }

    public int Login1(String email, String password) {
        String mdp_enc =  EncryptMdp(password) ;
        int id1;
        String req = "SELECT * FROM user WHERE email ='" + email + "'AND password ='" + mdp_enc + "' AND role='troqeur'";
        try {
            ste = cnx.createStatement();
            // ResultSet rs = st.executeQuery(request);
            ResultSet rs = ste.executeQuery(req);
            rs.next();
            id1 = rs.getInt(1);

            System.out.println(id1);
            return id1;
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
            //  System.out.println("l'utilisateur n'existe pas "); 
            return -1;
        }

    }

    
          public int Login2(String email, String password) {
        String mdp_enc =  EncryptMdp(password) ;
        int id2;
        String req = "SELECT * FROM user WHERE email ='" + email + "'AND password ='" + mdp_enc + "' AND role='livreur'";
        try {
            ste = cnx.createStatement();
            // ResultSet rs = st.executeQuery(request);
            ResultSet rs = ste.executeQuery(req);
            rs.next();
            id2 = rs.getInt(1);

            return id2;
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
            //  System.out.println("l'utilisateur n'existe pas "); 
            return -1;
        }

    }
    
          
          public int Login3(String email, String password) {
        String mdp_enc =  EncryptMdp(password) ;
        int id3;
        String req = "SELECT * FROM user WHERE email ='" + email + "'AND password ='" + mdp_enc + "' AND role='expert'";
        try {
            ste = cnx.createStatement();
            // ResultSet rs = st.executeQuery(request);
            ResultSet rs = ste.executeQuery(req);
            rs.next();
            id3 = rs.getInt(1);

            
            return id3;
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
            //  System.out.println("l'utilisateur n'existe pas "); 
            return -1;
        }

    }
    
    public boolean test_used_email(User u1) {
        int a;
        String req = "select id from user WHERE email = '" + u1.getEmail() + "'";
        try {
            ste = cnx.createStatement();
            ResultSet rs = ste.executeQuery(req);
            rs.next();
            a = rs.getInt("id");
            return false;
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        return true;
    }

    public User getbyemail_user(String a) {
        User c = new User();
        String request;
        request = "SELECT * FROM user WHERE email ='" + a + "'";
        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(request);
            while (rs.next()) {
                c = adduser(rs);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return c;
    }
    
//password encryption
    
    public String EncryptMdp (String mdp_input) 
    {
 
     try {
             MessageDigest   messageDigest = MessageDigest.getInstance("MD5");
             messageDigest. update(mdp_input.getBytes());
             byte[] resultByteArray = messageDigest.digest();
              StringBuilder sb = new StringBuilder();
          for (byte b : resultByteArray)
          {
        sb.append (String.format("%02x", b));
           }
             return sb.toString();
      } catch (NoSuchAlgorithmException ex) {
              Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
      } 
     return "";
 
       }
    
    
  
    public void Mdp_Oublie (String x) throws Exception // générer le token  
   {  
         
        Random rand = new Random();
       int token = rand.nextInt(99999);
       String mdp= EncryptMdp(String.valueOf(token));
     String req = "UPDATE `user` SET password ='"+mdp+"'  WHERE email='" + x + "'";
        try {
            ste = cnx.createStatement();
            ste.executeUpdate(req);
            System.out.println("token envoyé par sms");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
        
        
        String ACCOUNT_SID = System.getenv("TWILIO_ACCOUNT_SID");
         String AUTH_TOKEN = System.getenv("TWILIO_AUTH_TOKEN");

        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
        com.twilio.rest.api.v2010.account.Message message = com.twilio.rest.api.v2010.account.Message.creator(
                new PhoneNumber("+21600000000"),
                new PhoneNumber("+12764448758"),
                 "id=" + token )
            .create();
        
        System.out.println(message.getSid());
          sendMail("user@example.com",String.valueOf(token));
        
    }

    @Override
    public void sendsms(int x) {
        
          String ACCOUNT_SID = System.getenv("TWILIO_ACCOUNT_SID");
         String AUTH_TOKEN = System.getenv("TWILIO_AUTH_TOKEN");

        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
        com.twilio.rest.api.v2010.account.Message message = com.twilio.rest.api.v2010.account.Message.creator(
                new PhoneNumber("+21600000000"),
                new PhoneNumber("+12764448758"),
                 "id=" + x  )
            .create();

        System.out.println(message.getSid());
    
    }
    
    
     public static void sendMail(String recepient,String htmlCode) throws Exception {
        System.out.println("Preparing to send email");
        Properties properties = new Properties();

        //Enable authentication
        properties.put("mail.smtp.auth", "true");
        //Set TLS encryption enabled
        properties.put("mail.smtp.starttls.enable", "true");
        //Set SMTP host
        properties.put("mail.smtp.host", "smtp.gmail.com");
        //Set smtp port
        properties.put("mail.smtp.port", "587");

        //Your gmail address
        String myAccountEmail = System.getenv("TROCIT_MAIL_USER");
        //Your gmail password
        String password = System.getenv("TROCIT_MAIL_PASSWORD");

        //Create a session with account credentials
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(myAccountEmail, password);
            }
        });

        //Prepare email message
        Message message = prepareMessage(session, myAccountEmail, recepient, htmlCode);

        //Send mail
        Transport.send(message);
        System.out.println("Message sent successfully");
    }

    private static Message prepareMessage(Session session, String myAccountEmail, String recepient,String htmlCode) {
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(myAccountEmail));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(recepient));
            message.setSubject("New password");
            message.setContent(htmlCode,"text/html");
            return message;
        } catch (MessagingException ex) {
            Logger.getLogger(Userservices.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
 

   
    
    
}
    
    

    
    
    
    
        

    
    

   

