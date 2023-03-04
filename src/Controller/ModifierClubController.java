/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import static Controller.AfficherClubController.m;
import static Controller.AfficherClubController.s;
import Models.Club;
import Services.ClubServices;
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
public class ModifierClubController implements Initializable {

    @FXML
    private TextField Club_name;
    @FXML
    private TextField Manager_name;
    @FXML
    private TextField Capacity;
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
    private void Modifier(ActionEvent event) {
        
        LocalDate localDate = LocalDate.now();
		
                
                {
			//ID est un auto incremente il ne sera pas utulise dans la requete d'ajout
			Club c = new Club(Club_name.getText(),Manager_name.getText(),Integer.valueOf(Capacity.getText()),Location.getText(),s);        	
			ClubServices sp = new ClubServices();

                        sp.modifierClub(c,m);

		}
    }
    
}
