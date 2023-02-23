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
    private Button modifier;
    @FXML
    private Button delete;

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
    }      
    
    @FXML
    private void modifier(ActionEvent event) {
        
    }

    @FXML
    private void delete(ActionEvent event) {
        
    }
    
}
