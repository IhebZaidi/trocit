/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import models.Categorie;
import services.categorieService;
import services.offreService;

/**
 * FXML Controller class
 *
 * @author ncib
 */
public class AjoutcategorieController implements Initializable {

    @FXML
    private TextField TFnomCategorie;
    @FXML
    private TextArea TAdescriptionCategorie;
    @FXML
    private ChoiceBox<String> CBidModifCategorie;
    @FXML
    private TextArea TAdescriptionModifCategorie;
    @FXML
    private ChoiceBox<String> CBidSuppCategorie;
categorieService cs = new categorieService(); 
    offreService os = new offreService();
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        List<String> listecategorie =cs.affichercategorieId() ; 
       CBidSuppCategorie.getItems().addAll(listecategorie); 
       CBidModifCategorie.getItems().addAll(listecategorie);
    }    

    @FXML
    private void ajouterCategorie(ActionEvent event) {
          Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Alert");
        alert.setHeaderText("Champ obligatoire");
        if (TFnomCategorie.getText().isEmpty()){
            alert.setContentText("Saisir le nom de categorie ! ");
            alert.showAndWait();
            
        }
        if (TAdescriptionCategorie.getText().isEmpty()){
            alert.setContentText("Saisir la description de categorie ! ");
            alert.showAndWait();
        }
        else {
              Alert alert2 = new Alert(Alert.AlertType.INFORMATION);
		alert2.setTitle("Ajout");
		alert2.setHeaderText(null);
		alert2.setContentText("Categorie ajouté avec succés!");
            Categorie c = new Categorie(TFnomCategorie.getText(),TAdescriptionCategorie.getText()); 
            
            cs.ajouterCategorie(c);
            alert2.showAndWait();
        
    }
    }

    @FXML
    private void modiferCategorie(ActionEvent event) {
          Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Alert");
        alert.setHeaderText("Champ obligatoire");
        if (CBidModifCategorie.getValue()==null){
            alert.setContentText("Saisir le nom de categorie ! ");
            alert.showAndWait();
            
        }
        if (TAdescriptionModifCategorie.getText().isEmpty()){
            alert.setContentText("Saisir la description de categorie ! ");
            alert.showAndWait();
        }
             else {
           // Categorie c = new Categorie(TFnomCategorie.getText(),TAdescriptionCategorie.getText()); 
                    Alert alert2 = new Alert(Alert.AlertType.INFORMATION);
		alert2.setTitle("Modification");
		alert2.setHeaderText(null);
		alert2.setContentText("Categorie modifié avec succés!");
            cs.modifierCategorie(CBidModifCategorie.getValue(),TAdescriptionModifCategorie.getText());
            alert2.showAndWait();
        
    }
    }

    @FXML
    private void supprimerCategorie(ActionEvent event) {
                Alert alert2 = new Alert(Alert.AlertType.INFORMATION);
		alert2.setTitle("Suppression");
		alert2.setHeaderText(null);
		alert2.setContentText("Categorie supprimée avec succés!");
         cs.supprimerCategorie(CBidSuppCategorie.getValue());
         alert2.showAndWait();
    }
    
}
