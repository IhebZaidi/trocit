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
import javafx.scene.control.DatePicker;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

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
    private TabPane tab;
    @FXML
    private DatePicker DateDP;
       
     //  private final ObservableList<String> data = FXCollections.observableArrayList();
   // @FXML
   // private ListView<Expertise> listviewls;
  /*
    @FXML
    private TextField DATETFM;
    @FXML
    private TextField DESCTFM;
    @FXML
    private TextField TITRETFM;
       */
    /**
     * Initializes the controller class.
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         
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
			
			Expertise e = new Expertise(TitreTf.getText(),DescriptionTF.getText(),resDate);        	
			

                        es.ajouterexpertise(e);

		}
    }

   
/*
    @FXML
    private void Supprimer(ActionEvent event) {
        
       Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Supprimer Expertise");
		alert.setHeaderText(null);
		alert.setContentText("Expertise supprimé avec succès ! !");
		alert.showAndWait();
     //   es.supprimerexpertise(CHOICEBOX.getValue());

   
        
    }

    @FXML
    private void Modifier(ActionEvent event) {
        
LocalDate localDate = LocalDate.now(); 
 Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Modifier Expertise");
		alert.setHeaderText(null);
		alert.setContentText("Expertise Modifié avec succès ! !");
		alert.showAndWait();
           
        Expertise e = new Expertise(TitreTf.getText(),DescriptionTF.getText(),Date.valueOf(localDate));  
          // es.modifierexpertise(e, .getValue());
        
    }

    
    
  
    
    
  */  
    
}
