/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import Models.Expertise;
import Services.ExpertiseService;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import static java.time.temporal.TemporalQueries.localDate;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author MSI
 */
public class AjouterFXMLController implements Initializable {

    @FXML
    private TabPane tab;
    @FXML
    private AnchorPane DateDP;
    @FXML
    private TextField TitreTf;
    @FXML
    private TextArea DescriptionTF;
    //var
       ExpertiseService es = new ExpertiseService();
       
       private final ObservableList<String> data = FXCollections.observableArrayList();
    @FXML
    private ListView<Expertise> listviewls;
    @FXML
    private ChoiceBox<Integer> CHOICEBOX;
    @FXML
    private ChoiceBox<Integer> CHOICEBOX2;
    @FXML
    private TextField DATETFM;
    @FXML
    private TextField DESCTFM;
    @FXML
    private TextField TITRETFM;
    /**
     * Initializes the controller class.
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         List<Integer> listexpertise =es.afficherexpertiseId(); 
       CHOICEBOX.getItems().addAll(listexpertise);
       CHOICEBOX2.getItems().addAll(listexpertise);
       
    }    

    @FXML
    private void ajouter(ActionEvent event) {
       LocalDate localDate = LocalDate.now();
		
		if ( TitreTf.getText().isEmpty() || DescriptionTF.getText().isEmpty()) {

			Alert al = new Alert(Alert.AlertType.INFORMATION);
			al.setTitle("Controle de saisie");
			al.setHeaderText("Erreur de saisie !");
			al.setContentText("Les données sont vides !");
			al.show();
		}else
                
                {
			
			Expertise e = new Expertise(TitreTf.getText(),DescriptionTF.getText(),Date.valueOf(localDate));        	
			

                        es.ajouterexpertise(e);

		}
    }

    @FXML
    private void afficher(ActionEvent event) {
        
        
           List<Expertise> ls = es.afficherexpertise();
         listviewls.getItems().clear();
         listviewls.getItems().addAll(ls);
       
}

    @FXML
    private void Supprimer(ActionEvent event) {
        
       Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Supprimer Expertise");
		alert.setHeaderText(null);
		alert.setContentText("Expertise supprimé avec succès ! !");
		alert.showAndWait();
        es.supprimerexpertise(CHOICEBOX.getValue());

   
        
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
           es.modifierexpertise(e, CHOICEBOX2.getValue());
        
    }

    
    
  
    
    
    
    
}
