/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;


import models.Expertise;
import services.ExpertiseService;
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
import static controller.ProfileExpertiseController.x;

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

         String resTitre = TITRETFM.getText();
        String resDESC = DESCTFM.getText();
        Date resDateDemande = Date.valueOf(localDate);
        setTextField(TITRETFM.getText(),DESCTFM.getText());

        
        
        
 Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Modifier Expertise");
		alert.setHeaderText(null);
		alert.setContentText("Expertise Modifié avec succès ! !");
		alert.showAndWait();
           
      Expertise e = new Expertise(resTitre,resDESC,Date.valueOf(localDate),controller.ClientitemController.of);  
          int x = controller.ClientitemController.of.getId();
      es.modifierexpertise(e,controller.ProfileExpertiseController.x);
    }
    void setTextField(String titreid, String descid) {

        TITRETFM.setText(titreid);
        DESCTFM.setText(descid);
        
        




    }
    
}
