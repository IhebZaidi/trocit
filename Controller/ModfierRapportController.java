/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;


import Models.Rapport;
import Services.RapportService;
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
 Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Modifier Expertise");
		alert.setHeaderText(null);
		alert.setContentText("rapport Modifié avec succès ! !");
		alert.showAndWait();
           
        Rapport r = new Rapport(TitreTF.getText(),DescTF.getText(),Date.valueOf(localDate)); 
            rs.modifierrapport(r,Rapport_ADMINController.y);
        
    }
    
}
