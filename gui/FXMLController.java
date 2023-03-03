/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import controller.WelcomeController;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import models.Wallet;
import services.Userservices;
import services.Walletservices;

/**
 * FXML Controller class
 *
 * @author ncib
 */
public class FXMLController implements Initializable {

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
    
}
