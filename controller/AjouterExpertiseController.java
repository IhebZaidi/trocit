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
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import models.Offre;

/**
 * FXML Controller class
 *
 * @author MSI
 */
public class AjouterExpertiseController implements Initializable {

  //  @FXML
   // private TabPane tab;
   // @FXML
 //   private AnchorPane DateDP;
    @FXML
    private TextField TitreTf;
    @FXML
    private TextArea DescriptionTF;
    //var
       ExpertiseService es = new ExpertiseService();
    @FXML
    private DatePicker DateDP;
    @FXML
    private Label idproduit;
       
     
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         idproduit.setText(String.valueOf(controller.ClientitemController.of.getId()));
    }    

    @FXML
    private void ajouter(ActionEvent event) {
       LocalDate localDate = DateDP.getValue();
       Date resDate = Date.valueOf(localDate);
		
		if ( TitreTf.getText().isEmpty() || DescriptionTF.getText().isEmpty()) {

			Alert al = new Alert(Alert.AlertType.INFORMATION);
			al.setTitle("Controle de saisie");
			al.setHeaderText("Erreur de saisie !");
			al.setContentText("Les données sont vides !");
			al.show();
		}else
                
                {
                    Alert alert = new Alert(AlertType.INFORMATION);
                    alert.setTitle("Ajouter Expertise");
                    alert.setHeaderText(null);
                    alert.setContentText("Expertise Ajouté avec succès ! !");
                    alert.showAndWait();
			
			Expertise e = new Expertise(TitreTf.getText(),DescriptionTF.getText(),resDate,controller.DetailOffreController.oo);        	
			

                        es.ajouterexpertise(e,controller.DetailOffreController.oo);

		}
    }

   

    
}
