

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import controller.WelcomeController;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import models.User;

/**
 * FXML Controller class
 *
 * @author ncib
 */
public class ProfileController implements Initializable {

    @FXML
    private Label nom;
    @FXML
    private Label prenom;
    @FXML
    private Label numero;
    @FXML
    private Label adresse;
    @FXML
    private Label jeton;
    @FXML
    private Button modifier;
    @FXML
    private Button delete;
    @FXML
    private Button acheter;

    /**
     * Initializes the controller class.
     */
    
   
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        
        
           nom.setText(WelcomeController.v.getNom());
           prenom.setText(WelcomeController.v.getPrenom());
           numero.setText(String.valueOf(WelcomeController.v.getNumero()));
           adresse.setText(WelcomeController.v.getAdresse());
           jeton.setText(String.valueOf(WelcomeController.v.getWallet().getNb_jeton()));
    }      
    
    @FXML
    private void modifier(ActionEvent event) {
        
    }

    @FXML
    private void delete(ActionEvent event) throws IOException {
        
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/donnerpassword.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }

    @FXML
    private void acheter(ActionEvent event) throws IOException {
        
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/acheterjeton.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show();
        
    }
    
}
