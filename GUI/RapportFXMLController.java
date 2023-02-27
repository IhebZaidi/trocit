/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;


import Models.Expertise;
import Models.Rapport;
import Services.ExpertiseService;
import Services.RapportService;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author MSI
 */
public class RapportFXMLController implements Initializable {

     private final ObservableList<String> data = FXCollections.observableArrayList();
    RapportService rs = new RapportService();
    Expertise e = new Expertise();
    ExpertiseService es = new ExpertiseService();
    @FXML
    private AnchorPane DateP;
    @FXML
    private TextArea DescriptionTF;
    @FXML
    private TextField TitreTF;
    @FXML
    private ListView<Rapport> listv;
    @FXML
    private ChoiceBox<Integer> CHOICEBOX;
    @FXML
    private ChoiceBox<Integer> CHOICEBOX2;
    @FXML
    private TextField DescTF;
    @FXML
    private TextField DateDS;
    @FXML
    private ChoiceBox<Integer> CHOICEBOX3;

    /**
     * Initializes the controller class.
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        List<Integer> listrapport =rs.afficherRapportRef(); 
       CHOICEBOX.getItems().addAll(listrapport);
       CHOICEBOX2.getItems().addAll(listrapport);
        List<Integer> listexpertise =es.afficherexpertiseId(); 
       CHOICEBOX3.getItems().addAll(listexpertise);
        List<Rapport> ls = rs.afficherrapport();
         listv.getItems().clear();
         listv.getItems().addAll(ls);
    }    

    @FXML
    private void AjouterR(ActionEvent event) {
        LocalDate localDate = LocalDate.now();
         
          /*
		if ( TitreTF.getText().isEmpty() || DescriptionTF.getText().isEmpty()) {

			Alert al = new Alert(Alert.AlertType.INFORMATION);
			al.setTitle("Controle de saisie");
			al.setHeaderText("Erreur de saisie !");
			al.setContentText("Les données sont vides !");
			al.show();
		}else
                */
             //   {
			
			Rapport r = new Rapport(TitreTF.getText(),DescriptionTF.getText(),Date.valueOf(localDate),CHOICEBOX3.getSelectionModel().getSelectedIndex());        	
            
			

                       rs.ajouterapport(r);

		//}
    }

 

    @FXML
    private void SUPPRIMERR(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Supprimer un rapport");
		alert.setHeaderText(null);
		alert.setContentText("Rapport supprimé avec succès ! !");
		alert.showAndWait();
         rs.supprimerrapport(CHOICEBOX.getValue());
    }

    @FXML
    private void Modifier(ActionEvent event) {

        LocalDate localDate = LocalDate.now(); 
          Expertise e = new Expertise();
           Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Modifier un rapport");
		alert.setHeaderText(null);
		alert.setContentText("Rapport modifié avec succès ! !");
		alert.showAndWait();
           
           //  Rapport r = new Rapport(TitreTF.getText(),DescriptionTF.getText(),Date.valueOf(localDate),id_expertise.getText());   
           //rs.modifierrapport(r, CHOICEBOX2.getValue());
    }

   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
