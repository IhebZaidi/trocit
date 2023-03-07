/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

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
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author ncib
 */
public class DashboardadminController implements Initializable {

    @FXML
    private Button user;
    @FXML
    private Button troc;
    @FXML
    private Button offre;
    @FXML
    private Button don;
    @FXML
    private Button expert;
    @FXML
    private Button club;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void user(ActionEvent event) throws IOException {
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/admininterface.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }

    @FXML
    private void troc(ActionEvent event) throws IOException {
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/TrocAdmin.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }

    @FXML
    private void don(ActionEvent event) {
    }

    @FXML
    private void expert(ActionEvent event) throws IOException {
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/ExpertiseADMIN.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }

    @FXML
    private void club(ActionEvent event) throws IOException {
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/clubview.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
        
        
    }

    @FXML
    private void offre(ActionEvent event) throws IOException {
        
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/offreadmin.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }
    
}
