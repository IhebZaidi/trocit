/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import static controller.AfficheAssociationController.k;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import models.association;
import services.associationservice;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class ModifAssociationController implements Initializable {
    
    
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
        
		
                
                {
			//ID est un auto incremente il ne sera pas utulise dans la requete d'ajout
			associationservice  as = new associationservice ();
                        
                        association a = new association(nom.getText(),adresse.getText(),metier.getText(),"ggg",responsable.getText());
                
                

                        as.modifierAssociation(a,Controller.AssociationADMINController.x);
                        Alert c = new Alert(Alert.AlertType.INFORMATION, "Association modifier avec succes");
                        c.show();
		}
                
    }
    
    public void setTextField(String n, String genre, String price, String r) {

        nom.setText(n);
        adresse.setText(genre);
        metier.setText(price);
        responsable.setText(r);


    }

    
}
