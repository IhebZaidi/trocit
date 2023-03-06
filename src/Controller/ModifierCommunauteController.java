/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import static Controller.AfficherCommunauteController.k;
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
public class ModifierCommunauteController implements Initializable {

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
    private void Modifier(ActionEvent event) {
        
        LocalDate localDate = LocalDate.now();
		
                {
			//ID est un auto incremente il ne sera pas utulise dans la requete d'ajout
			Communaute c = new Communaute(Nom.getText(),Description.getText(),Type.getText(),Location.getText(),Date.valueOf(localDate));        	
			CommunauteServices sp = new CommunauteServices();

                        sp.modifierCommunaute(c,k);

		}
    }
    
}
