/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import Models.Club;
import Services.ClubServices;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class AfficherClubController implements Initializable {

    @FXML
    private ListView<Club> listeview;
    
    ClubServices ds = new ClubServices(); 
    List<Club> listClub;
    
    private final ObservableList<String> data = FXCollections.observableArrayList();
   
       
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        List<Club> listDon = ds.afficherClub();
        listeview.getItems().clear();
        listeview.getItems().addAll(listDon);
        
    }
        

    @FXML
    private void Modifier(MouseEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/ModifierClub.fxml"));
            
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.initStyle(StageStyle.UTILITY);
            stage.show();
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    @FXML
    private void Supprimer(MouseEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/SupprimerClub.fxml"));
            
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.initStyle(StageStyle.UTILITY);
            stage.show();
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    @FXML
    private void Ajouter(MouseEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/AjouterClub.fxml"));
            
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.initStyle(StageStyle.UTILITY);
            stage.show();
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
    
}
