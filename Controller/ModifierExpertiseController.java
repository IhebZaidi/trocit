/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;


import Models.Expertise;
import Services.ExpertiseService;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import Controller.ExpertiseADMINController;

/**
 * FXML Controller class
 *
 * @author MSI
 */
public class ModifierExpertiseController implements Initializable {

    @FXML
    private TextField DATETFM;
    @FXML
    private TextField DESCTFM;
    @FXML
    private TextField TITRETFM;
ExpertiseService es = new ExpertiseService();
    /**
     * Initializes the controller class.
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void Modifier(ActionEvent event) {
        LocalDate localDate = LocalDate.now(); 
 Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Modifier Expertise");
		alert.setHeaderText(null);
		alert.setContentText("Expertise Modifié avec succès ! !");
		alert.showAndWait();
           
        Expertise e = new Expertise(TITRETFM.getText(),DESCTFM.getText(),Date.valueOf(localDate));  
           es.modifierexpertise(e,ExpertiseADMINController.x);
    }
    
}
