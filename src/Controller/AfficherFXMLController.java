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
import java.sql.Date;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class AfficherFXMLController implements Initializable {

    @FXML
    private TableView<Communaute> afficher;
    @FXML
    private TableColumn<Communaute, String> Nom;
    @FXML
    private TableColumn<Communaute, String> Description;
    @FXML
    private TableColumn<Communaute,String> Type;
    @FXML
    private TableColumn<Communaute, String> Location;
    @FXML
    private TableColumn<Communaute, Date> Date;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         CommunauteServices ps= new CommunauteServices();
         
        List<Communaute> listProduit;
        listProduit = ps.afficherCommunaute();
        ObservableList<Communaute> liste = FXCollections.observableList(listProduit);
      
        Nom.setCellValueFactory(new PropertyValueFactory<>("Nom"));
        Description.setCellValueFactory(new PropertyValueFactory<>("Description"));
        Type.setCellValueFactory(new PropertyValueFactory<>("Type"));
        Location.setCellValueFactory(new PropertyValueFactory<>("Location"));
        Date.setCellValueFactory(new PropertyValueFactory<>("Date"));
        
       
        afficher.setItems(liste);
        // TODO
        // TODO
    }    

    @FXML
    private void Modifier(MouseEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/ModifierFXML.fxml"));
            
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
            Parent root = FXMLLoader.load(getClass().getResource("../gui/SupprimerFXML.fxml"));
            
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
            Parent root = FXMLLoader.load(getClass().getResource("../gui/AjouterFXML.fxml"));
            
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
