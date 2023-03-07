/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import controller.WelcomeController;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import models.User;
import models.Wallet;
import services.Userservices;
import services.Walletservices;

/**
 * FXML Controller class
 *
 * @author ncib
 */
public class ProfilController implements Initializable {

    @FXML
    private TextField nom;
    @FXML
    private TextField prenom;
    @FXML
    private TextField adresse;
    @FXML
    private TextField email;
    @FXML
    private TextField numero;
    
    @FXML
    private PasswordField password;
    @FXML
    private Label jetonn;
    @FXML
    private Button acheter;
    @FXML
    private TextField nbjeton;
    @FXML
    private Button expertise;
public User t =new User();
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
         Userservices GS = new Userservices();
        
           nom.setText(WelcomeController.v.getNom());
           prenom.setText(WelcomeController.v.getPrenom());
           numero.setText(String.valueOf(WelcomeController.v.getNumero()));
           adresse.setText(WelcomeController.v.getAdresse());
           jetonn.setText(String.valueOf(WelcomeController.v.getWallet().getNb_jeton()));
           email.setText(WelcomeController.v.getEmail());
           password.setText(WelcomeController.v.getPassword());
           
        
    }    

    @FXML
    private void acheter(ActionEvent event) {
        
         Walletservices wsd ;
        wsd = new Walletservices();
        int bb=WelcomeController.v.getWallet().getNb_transaction();
       
        int aa=Integer.valueOf(nbjeton.getText()) + WelcomeController.v.getWallet().getNb_jeton();
        System.out.println(bb);
        bb++;
         System.out.println(bb);
       Wallet t = new Wallet(aa,bb,"azeeza");
       wsd.modifierwallet(t,WelcomeController.v.getWallet().getId_wallet());
        
        
    }

    @FXML
    private void mesOffres(ActionEvent event) {
              FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../gui/profileOffre.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(ClientitemController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                           
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
    }

    @FXML
    private void mesTrocs(ActionEvent event) {
                             FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../gui/profileTroc.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(ClientitemController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                           
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
    }

    @FXML
    private void expertise(ActionEvent event) {
        
        
                            FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../gui/ProfileExpertise.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(ClientitemController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                           
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
        
    }

    @FXML
    private void modifer(ActionEvent event) {
          String  resProd1=nom.getText();
         String resProd2= prenom.getText();
         int resNum1=  Integer.valueOf(numero.getText());
         String resNom1=  adresse.getText();
          
          String resNom2= email.getText();
         String resAdress1= password.getText();
        Userservices  ps = new Userservices ();
        Walletservices wcd = new Walletservices();
        
        User t = new User(resProd1,resProd2,resNum1,resNom1,resNom2,resAdress1,WelcomeController.v.getGenre(),"troqeur",WelcomeController.v.getWallet());
       
    

        ps.modifieruser(t,WelcomeController.v.getId());
        
        
    }
    
}
