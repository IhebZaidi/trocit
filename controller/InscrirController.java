/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controller;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import javafx.scene.control.TextField;
import models.User;
import models.Wallet;
import services.Userservices;
import services.Walletservices;





/**
 * FXML Controller class
 *
 * @author ncib
 */
public class InscrirController implements Initializable {
    
    
    @FXML
    private TextField nom;
    @FXML
    private TextField prenom;
    @FXML
     private TextField numero;
    @FXML
    private TextField email;
    @FXML
    private TextField adresse;
    @FXML
     private TextField password;
    @FXML
    private TextField genre;
    @FXML
    private TextField role;
    @FXML
    private Button ajouter;
    @FXML
    private TextField ConfirmPassword;
           
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
  
    
    @FXML
    private void ajouter(ActionEvent event) {
        String resProd1 = nom.getText();
        String resProd2 = prenom.getText();
        int resNom1 = Integer.valueOf(numero.getText());
        String resNom2 = email.getText();
        String resNum1 = adresse.getText();
        String resNum2= password.getText();
        String resNum4= ConfirmPassword.getText();
        String resAdress1 = genre.getText();
        String resAdress2 = role.getText();
        
        if(password.getText().toString().equals(ConfirmPassword.getText().toString())){
        
        Userservices pcd = new Userservices();
        Walletservices  ws = new Walletservices ();
        Wallet w5 = new Wallet(2,100,1,"20/01/2023");
        User t = new User(resProd1,resProd2,resNom1,resNom2,resNum1,resNum2,resAdress1,resAdress2,w5);
                 if (pcd.test_used_email(t)) {  pcd.ajouteruser(t);}
                 else {
                 Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("erreur !");
                alert.setHeaderText(null);
                alert.setContentText("used email!");
                alert.showAndWait();
                 }
      
        System.out.println("Done!");
        
        
        }
        else {
        
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("erreur !");
                alert.setHeaderText(null);
                alert.setContentText("Password incorrect!");
                alert.showAndWait();
        
        
        }
        
       
        
        
        
        
    }
    
    
    
    
    
    
}
