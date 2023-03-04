/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Models.Communaute;
import Services.CommunauteServices;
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
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class AfficherCommunauteController implements Initializable {

   @FXML
    private ListView<Communaute> listeview;
    public static int k;
    CommunauteServices ds = new CommunauteServices(); 
    List<Communaute> listClub;
    
    private final ObservableList<String> data = FXCollections.observableArrayList();
   
       
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        List<Communaute> listDon = ds.afficherCommunaute();
        listeview.getItems().clear();
        listeview.getItems().addAll(listDon);
        
    }   

    @FXML
    private void Modifier(MouseEvent event) {
        
         int selectedIndex = listeview.getSelectionModel().getSelectedIndex();
        
        if (selectedIndex >= 0) {
            Communaute c = listeview.getSelectionModel().getSelectedItem();
             k=c.getId();
             System.out.println(c.getId());
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/ModifierCommunaute.fxml"));
            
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

    @FXML
    private void Supprimer(MouseEvent event) {
        
     int selectedIndex = listeview.getSelectionModel().getSelectedIndex();
        
        if (selectedIndex >= 0) {
            Communaute c = listeview.getSelectionModel().getSelectedItem();
             k=c.getId();
             System.out.println(c.getId());
       CommunauteServices com = new CommunauteServices();
        
      
        Communaute cc = new Communaute();
    
         com.supprimerCommunaute(k);
        System.out.println("Done!");
        }
        
    }

    @FXML
    private void Ajouter(MouseEvent event) {
         try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/AjouterCommunaute.fxml"));
            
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
    private void AjouterClub(MouseEvent event) {
        int selectedIndex = listeview.getSelectionModel().getSelectedIndex();
        
        if (selectedIndex >= 0) {
            Communaute c = listeview.getSelectionModel().getSelectedItem();
             k=c.getId();
             System.out.println(c.getId());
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
    
}
