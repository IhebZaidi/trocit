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
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import models.association;
import service.associationservice;


/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class AjoutassoController implements Initializable {
    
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
        
        
    }    
    @FXML
    private void Ajouter(ActionEvent event) {
           
		
        association a = new association();

        
        String resEtat = nom.getText();
        String resEtat1 = adresse.getText();
        String resEtat2 = metier.getText();
        String resEtat3 = responsable.getText();


                

       

        
        associationservice  as = new associationservice ();

        a = new association(resEtat,resEtat1,resEtat2,"aaaa",resEtat3);
                
        as.ajoutAssociation(a);
    }
}
