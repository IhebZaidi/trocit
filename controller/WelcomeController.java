/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import static javafx.application.Application.launch;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.User;
import services.Userservices;


/**
 * FXML Controller class
 *
 * @author ncib
 */
public class WelcomeController implements Initializable {
public static User v = new User();
public static String az;
    
    @FXML
    private TextField email;
    @FXML
    private TextField password;
    
    @FXML
    private Button login; 
    @FXML
    private Button signup;
    @FXML
    private Button forget;
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
 
    
    
    @FXML
    private void signup(ActionEvent event) throws IOException {
            
        
            Parent root1 = FXMLLoader.load(getClass().getResource("../gui/inscrirtroqeur.fxml"));
            Scene scene1 = new Scene(root1);
            Stage stage1;
            stage1 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage1.setScene(scene1);
            stage1.show();  
            
            
             
            
            
    }
    
    
    
    
    

    @FXML
    private void login(ActionEvent event) throws IOException {
        User u = new User();
         
       
        Userservices GS = new Userservices();
        int id;
        int id1;
        int id2;
        int id3;
        id1=GS.Login1(email.getText().toString(), password.getText().toString());
        id = GS.Login(email.getText().toString(), password.getText().toString());
        id2 =GS.Login2(email.getText().toString(), password.getText().toString());
         id3 =GS.Login3(email.getText().toString(), password.getText().toString());

        
        if (id!= (-1)){
            v = GS.getbyemail_user(email.getText().toString());
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/dashboardadmin.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        //az=email.getText();
        
        
        }
        
         if (id1!= (-1)){
            v = GS.getbyemail_user(email.getText().toString());
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/clientinterface.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
            az=email.getText();
        
        
        }
         
         if (id2!= (-1)){
            v = GS.getbyemail_user(email.getText().toString());
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/LivraisonAdmin.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
            az=email.getText();
        
        
        }
        
        
        else{
        Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("");
		alert.setHeaderText("");
		alert.setContentText("Verifier vos données ");
                alert.showAndWait();
       }
       
        }

    @FXML
    private void forget(ActionEvent event) throws Exception {
        
        if (email.getText().isEmpty()   ) {
        // Alert user to fill in all fields
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText("Veuillez entrez votre mail");
        alert.showAndWait();
        return;
    }
        
         Userservices GS = new Userservices();
        
           GS.Mdp_Oublie(email.getText().toString()); 
           
        
    }

        
        
    
    
    
}
