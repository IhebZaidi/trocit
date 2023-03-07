/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;


import models.Expertise;
import models.Rapport;
import services.ExpertiseService;
import services.RapportService;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;

import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import models.Categorie;
import models.Offre;
import models.User;
import models.Wallet;

/**
 * FXML Controller class
 *
 * @author MSI
 */
public class RapportFXMLController implements Initializable {
      ObservableList<String> etatrapportlist = FXCollections.observableArrayList("verifié","non verifié");

     private final ObservableList<String> data = FXCollections.observableArrayList();
    RapportService rs = new RapportService();
    Expertise e = new Expertise();
    ExpertiseService es = new ExpertiseService();
    //@FXML
  //  private AnchorPane DateP;
    @FXML
    private TextArea DescriptionTF;
    @FXML
    private TextField TitreTF;
    @FXML
    private AnchorPane DateP;
    @FXML
    private DatePicker DateDPR;
    @FXML
    private Label refoffre;
    @FXML
    private Label ide;
    @FXML
    private ChoiceBox<String> ChoicrboxetatR;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
      ide.setText(String.valueOf(ExpertiseADMINController.y));
      
        ChoicrboxetatR.setItems(etatrapportlist);
    }    

    @FXML
    private void AjouterR(ActionEvent event) {
        LocalDate localDate = DateDPR.getValue();
        Date resDate = Date.valueOf(localDate);
         
          
		if ( TitreTF.getText().isEmpty() || DescriptionTF.getText().isEmpty()) {

			Alert al = new Alert(Alert.AlertType.INFORMATION);
			al.setTitle("Controle de saisie");
			al.setHeaderText("Erreur de saisie !");
			al.setContentText("Les données sont vides !");
			al.show();
		}else
                
                {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Ajouter Rapport");
		alert.setHeaderText(null);
		alert.setContentText("Rapport Ajouté avec succès ! !");
		alert.showAndWait();
                
                 Date a = new Date(2020-1900,11-1,10);
                    Wallet w5 = new Wallet(2, 100, 1, "20/01/2023");
       Categorie c = new Categorie("wa","testtest");  
        User p1 = new User(7,"fahmi", "zeidi", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w5);
       Offre o = new Offre("Smartphone","bien","Galaxy S22",a,c,p1);
                Expertise e = new Expertise (ExpertiseADMINController.y,"","", a,o);
               
			
			Rapport r = new Rapport(TitreTF.getText(),DescriptionTF.getText(),resDate,e,ChoicrboxetatR.getValue());       	
            
			

                       rs.ajouterapport(r,e);

		}
    }

 /*

    @FXML
    private void SUPPRIMERR(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Supprimer un rapport");
		alert.setHeaderText(null);
		alert.setContentText("Rapport supprimé avec succès ! !");
		alert.showAndWait();
         rs.supprimerrapport(CHOICEBOX.getValue());
    }
    */
/*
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

   
    
    */

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
