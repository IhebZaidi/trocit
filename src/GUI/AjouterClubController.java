/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import Models.Club;
import Services.ClubServices;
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
public class AjouterClubController implements Initializable {

    @FXML
    private TextField Club_name;
    @FXML
    private TextField Manager_name;
    @FXML
    private TextField Capacity;
    @FXML
    private TextField Location;
    @FXML
    private TextField Id_communaute;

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
		if ( Club_name.getText().isEmpty()
				|| Manager_name.getText().isEmpty() || Capacity.getText().isEmpty() || Location.getText().isEmpty() || Id_communaute.getText().isEmpty()) {

			Alert al = new Alert(Alert.AlertType.INFORMATION);
			al.setTitle("Controle de saisie");
			al.setHeaderText("Erreur de saisie !");
			al.setContentText("Les données sont vides !");
			al.show();
		}else
                
                {
			//ID est un auto incremente il ne sera pas utulise dans la requete d'ajout
			Club c = new Club(Club_name.getText(),Manager_name.getText(),Integer.valueOf(Capacity.getText()),Location.getText(),Integer.valueOf(Id_communaute.getText()));        	
			ClubServices sp = new ClubServices();

                        sp.ajouterClub(c);

		}
    }
    
}
