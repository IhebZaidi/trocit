/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import static controller.AfficheController.k;
import static controller.AfficheDonController.m;
import static controller.AfficheDonController.s;
import java.net.URL;
import java.sql.Date;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import models.Don;
import models.association;
import service.Donservice;
import service.associationservice;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class ModifDonController implements Initializable {

    @FXML
    private TextField produit;
    @FXML
    private TextField description;
    @FXML
    private TextField jeton;
    @FXML
    private TextField nom;
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    

    @FXML
    private void modif(ActionEvent event) {
        
        Date date = new Date(22,2,5);
        
			//ID est un auto incremente il ne sera pas utulise dans la requete d'ajout
			
                        Donservice  ds = new Donservice ();
                        associationservice  as = new associationservice ();
                        
                        
                        Don d = new Don((produit.getText()),"ggg",(description.getText()),date,Integer.valueOf(jeton.getText()),nom.getText(),s);
                
                

                        ds.modifierDon(d,m);

		}
    }

    
    

