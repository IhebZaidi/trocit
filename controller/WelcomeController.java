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
    
    @FXML
    private TextField email;
    @FXML
    private TextField password;
    
    @FXML
    private Button signup; 
    @FXML
    private Button login;
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
 
    
    
    @FXML
    private void signup(ActionEvent event) throws IOException {
            
        
            Parent root1 = FXMLLoader.load(getClass().getResource("../gui/inscrir.fxml"));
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
        
        id = GS.Login(email.getText().toString(), password.getText().toString());
        if (id!= (-1)){
            v = GS.getbyemail_user(email.getText().toString());
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/profile.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
        
        
        }
        
        
        
        
        else{
        Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("");
		alert.setHeaderText("");
		alert.setContentText("Verifier vos données ");
                alert.showAndWait();
       }
       
        }
        
        
    
    
    
}
