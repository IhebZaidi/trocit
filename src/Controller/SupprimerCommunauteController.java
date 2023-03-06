/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Services.CommunauteServices;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class SupprimerCommunauteController implements Initializable {

    @FXML
    private TextField Id;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void Supprimer(ActionEvent event) {
        LocalDate localDate = LocalDate.now();
		//DateTimeFormatter dtf= DateTimeFormatter.ofPattern("yyyy/mm/dd hh:mm");
		if ( Id.getText().isEmpty()) {

			Alert al = new Alert(Alert.AlertType.INFORMATION);
			al.setTitle("Controle de saisie");
			al.setHeaderText("Erreur de saisie !");
			al.setContentText("L'id est vides !");
			al.show();
		}else
                
                {
			//ID est un auto incremente il ne sera pas utulise dans la requete d'ajout
			//Communaute c = new Communaute(Integer.valueOf(Id.getText()));        	
			CommunauteServices sp = new CommunauteServices();

                        sp.supprimerCommunaute(Integer.valueOf(Id.getText()));

		}
        
        
        
    }
    
}
