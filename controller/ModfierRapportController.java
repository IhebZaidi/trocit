/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;


import models.Rapport;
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
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import models.Categorie;
import models.Expertise;
import models.Offre;
import models.User;
import models.Wallet;

/**
 * FXML Controller class
 *
 * @author MSI
 */
public class ModfierRapportController implements Initializable {

    @FXML
    private TextField TitreTF;
    @FXML
    private TextField DescTF;
    @FXML
    private TextField DateDS;
     
RapportService rs = new RapportService();
    @FXML
    private ChoiceBox<String> CHOICEBOXETAT;
     ObservableList<String> etatrapportlist = FXCollections.observableArrayList("verifié","non verifié");
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         CHOICEBOXETAT.setItems(etatrapportlist);
    }    

    @FXML
    private void Modifier(ActionEvent event) {
              LocalDate localDate = LocalDate.now(); 

         String resTitre = TitreTF.getText();
        String resDESC = DescTF.getText();
        Date resDate = Date.valueOf(localDate);
        setTextField(TitreTF.getText(),DescTF.getText());

        
        
        
 Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Modifier rapport");
		alert.setHeaderText(null);
		alert.setContentText("rapport Modifié avec succès ! !");
		alert.showAndWait();
                
                 Date a = new Date(2020-1900,11-1,10);
                    Wallet w5 = new Wallet(2, 100, 1, "20/01/2023");
       Categorie c = new Categorie("wa","testtest");  
        User p1 = new User(7,"fahmi", "zeidi", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w5);
       Offre o = new Offre("Smartphone","bien","Galaxy S22",a,c,p1);
                Expertise e = new Expertise (ExpertiseADMINController.y,"","", a,o);
               
			
		//	Rapport r = new Rapport(TitreTF.getText(),DescriptionTF.getText(),resDate,e);       

    
   
        Rapport r =new Rapport(); 
        r = new Rapport(resTitre,resDESC,resDate,e,CHOICEBOXETAT.getValue());
            rs.modifierrapport(r,Controller.Rapport_ADMINController.y);
        
    }
       void setTextField(String titreid, String descid) {

        TitreTF.setText(titreid);
        DescTF.setText(descid);
        
        




    }
    
}
