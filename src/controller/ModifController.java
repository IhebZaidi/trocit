/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import models.association;
import service.associationservice;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class ModifController implements Initializable {
    
    @FXML
    private TextField id;
    @FXML
    private TextField nom;
    @FXML
    private TextField adresse;
    @FXML
    private TextField metier;
    @FXML
    private TextField responsable;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void modif(ActionEvent event) {
        
		//DateTimeFormatter dtf= DateTimeFormatter.ofPattern("yyyy/mm/dd hh:mm");
		if ( id.getText().isEmpty()){

			Alert al = new Alert(Alert.AlertType.INFORMATION);
			al.setTitle("Controle de saisie");
			al.setHeaderText("Erreur de saisie !");
			al.setContentText("Entrer l'ID et les champs qui veut modifier !");
			al.show();
		}else
                
                {
			//ID est un auto incremente il ne sera pas utulise dans la requete d'ajout
			associationservice  as = new associationservice ();
                        
                        association a = new association((id.getText()),nom.getText(),adresse.getText(),metier.getText(),responsable.getText());
                
                

                        as.modifierAssociation(a,Integer.valueOf(id.getText()));

		}
    }
    
}
