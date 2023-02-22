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
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import models.Don;
import models.association;
import service.Donservice;
import java.sql.Date;
import java.time.LocalDate;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class AjoutController implements Initializable {

    @FXML
    private TextField nom;
    @FXML
    private TextField produit;
    @FXML
    private TextField jeton;
    @FXML
    private TextField description;
    
    
    
    
     
    @FXML
    private Button valider;


    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void valider(ActionEvent event) {
           LocalDate localDate = LocalDate.now();
		//DateTimeFormatter dtf= DateTimeFormatter.ofPattern("yyyy/mm/dd hh:mm");
		if ( nom.getText().isEmpty() || produit.getText().isEmpty() || jeton.getText().isEmpty() || description.getText().isEmpty()) {

			Alert al = new Alert(Alert.AlertType.INFORMATION);
			al.setTitle("Controle de saisie");
			al.setHeaderText("Erreur de saisie !");
			al.setContentText("Les données sont vides !");
			al.show();
		}else
                
                {
			//ID est un auto incremente il ne sera pas utulise dans la requete d'ajout
                        association a  = new association( 5,"red", "125","aaaaa","vbeufdvbu","fedi");
                        Don d = new Don(produit.getText(),"ggg",description.getText(),Date.valueOf(localDate),Integer.valueOf(jeton.getText()),nom.getText(),a);     
                        Donservice ds = new Donservice();

                        ds.ajoutDon(d);
                        System.out.println("Done!");

		}
    }
    
}
