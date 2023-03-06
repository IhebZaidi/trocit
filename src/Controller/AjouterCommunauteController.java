/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Models.Communaute;
import Services.CommunauteServices;
import java.net.URL;
import java.sql.Date;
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
public class AjouterCommunauteController implements Initializable {

    @FXML
    private TextField Nom;
    @FXML
    private TextField Description;
    @FXML
    private TextField Type;
    @FXML
    private TextField Location;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void Ajouter(ActionEvent event) {
            LocalDate localDate = LocalDate.now();
		//DateTimeFormatter dtf= DateTimeFormatter.ofPattern("yyyy/mm/dd hh:mm");
		if ( Nom.getText().isEmpty()
				|| Description.getText().isEmpty() || Type.getText().isEmpty() || Location.getText().isEmpty()) {
                                
			Alert al = new Alert(Alert.AlertType.INFORMATION);
			al.setTitle("Controle de saisie");
			al.setHeaderText("Erreur de saisie !");
			al.setContentText("Les données sont vides !");
			al.show();
		}else
                
                {
			//ID est un auto incremente il ne sera pas utulise dans la requete d'ajout
			Communaute c = new Communaute(Nom.getText(),Description.getText(),Type.getText(),Location.getText(),Date.valueOf(localDate));        	
			CommunauteServices sp = new CommunauteServices();

                        sp.ajouterCommunaute(c);

		}
    }
    
}
