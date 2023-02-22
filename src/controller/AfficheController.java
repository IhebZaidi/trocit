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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import models.association;
import service.associationservice;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class AfficheController implements Initializable {
    
    @FXML
    private TableView<association> afficher;
    
    @FXML
    private TableColumn<association, String> nom;
    @FXML
    private TableColumn<association, String> adresse;
    @FXML
    private TableColumn<association, String> metier;
    @FXML
    private TableColumn<association, String> image;
    @FXML
    private TableColumn<association, String> responsable;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        associationservice as = new associationservice(); 
        List<association> listassociation;
        listassociation = as.affichAssociation();
        ObservableList<association> liste = FXCollections.observableList(listassociation);
      
        
        nom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        adresse.setCellValueFactory(new PropertyValueFactory<>("adresse"));
        metier.setCellValueFactory(new PropertyValueFactory<>("metier"));
        image.setCellValueFactory(new PropertyValueFactory<>("image"));
        responsable.setCellValueFactory(new PropertyValueFactory<>("responsable"));


       
        afficher.setItems(liste);
    }    


   

    @FXML
    private void supprime(MouseEvent event) {
        
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/supprime.fxml"));
            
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
    private void modif(MouseEvent event) {
        
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/modif.fxml"));
            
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

    
    
