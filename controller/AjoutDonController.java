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
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import models.Don;
import models.association;
import services.Donservice;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import javafx.scene.control.ChoiceBox;
import services.Mail;
import services.associationservice;


/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class AjoutDonController implements Initializable {
    

    @FXML
    private TextField nom;
    @FXML
    private TextField produit;
    @FXML
    private TextField jeton;
    @FXML
    private TextField description;
    
    
    
    
     
   
    
    
    associationservice  as = new associationservice ();



    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
    }    

    @FXML
    private void valider(ActionEvent event) throws Exception {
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
                        Donservice ds = new Donservice();
                        Don d = new Don ((produit.getText()),"gggg",(description.getText()),(Date.valueOf(localDate)),(Integer.valueOf(jeton.getText())),(nom.getText()),Controller.AssociationADMINController.x);
                        

                        ds.ajoutDon(d);
                        Mail.sendMail("user@example.com", 1);
                        Alert a = new Alert(Alert.AlertType.INFORMATION, "Don ajouter avec succes");
                        a.show();
                        System.out.println("Done!");

		}
    }
    
}
