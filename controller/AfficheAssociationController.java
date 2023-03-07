/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import models.association;
import services.associationservice;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class AfficheAssociationController implements Initializable {
    
     @FXML
    private ListView<association> listeview;
     public static int k;
    
    associationservice as = new associationservice(); 
    List<association> listassociation;
    
    private final ObservableList<String> data = FXCollections.observableArrayList();
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        List<association> listDon = as.affichAssociation();
        listeview.getItems().clear();
        listeview.getItems().addAll(listDon);
    }    

    
      
    @FXML
    private void supprime(MouseEvent event) {
        
        int selectedIndex = listeview.getSelectionModel().getSelectedIndex();
        
        if (selectedIndex >= 0) {
            association r = listeview.getSelectionModel().getSelectedItem();
             k=r.getId();
             System.out.println(r.getId());
       associationservice ass = new associationservice();
        
      
        association a = new association();
    
         ass.supprimeAssociation(k);
        System.out.println("Done!");
    }
    }

    

    @FXML
    private void modif(MouseEvent event) {
            
        int selectedIndex = listeview.getSelectionModel().getSelectedIndex();
        
        if (selectedIndex >= 0) {
            association r = listeview.getSelectionModel().getSelectedItem();
             k=r.getId();
             System.out.println(r.getId());

        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/modifAssociation.fxml"));
            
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
    private void ajout(MouseEvent event) {
        
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/ajoutasso.fxml"));
            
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
    private void ajoutDon(ActionEvent event) {
        
        int selectedIndex = listeview.getSelectionModel().getSelectedIndex();
        
        if (selectedIndex >= 0) {
            association r = listeview.getSelectionModel().getSelectedItem();
             k=r.getId();
            
            System.out.println(r.getId());
          try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/ajoutDon.fxml"));
            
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
    

    
    
