/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Models.Communaute;
import Services.CommunauteServices;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class ModifiercommunauteController implements Initializable {

    @FXML
    private AnchorPane anchorme;
    @FXML
    private TextField namecamp;
    @FXML
    private TextField descriptioncomm;
    @FXML
    private TextField typecamp;
    @FXML
    private TextField locationcomm;
    Communaute thiscamp;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void annulercommunaute(ActionEvent event) throws IOException {
          anchorme.setVisible(false);
        
                           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/communauteview.fxml"));
                           Parent root =load.load();
                           communauteviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage s= new Stage();
                           s=(Stage)((Node)event.getSource()).getScene().getWindow();
                           s.setScene(ss);
                           s.show();
    }

    @FXML
    private void modifiercommunaute(ActionEvent event) throws IOException {
        CommunauteServices s = new CommunauteServices();
                            LocalDate localDate = LocalDate.now();


                      s.modifierCommunaute(new Communaute(namecamp.getText(), descriptioncomm.getText(), typecamp.getText(),locationcomm.getText(),Date.valueOf(localDate)), thiscamp.getId());
                        Alert a = new Alert(Alert.AlertType.INFORMATION, "votre publication est modifier ");
                        a.show();
        
                          anchorme.setVisible(false);
        
                           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/communauteview.fxml"));
                           Parent root =load.load();
                           communauteviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage se= new Stage();
                           se=(Stage)((Node)event.getSource()).getScene().getWindow();
                           se.setScene(ss);
                           se.show();
    }
    
    
     public void  getinfo (Communaute camp)
    {
        thiscamp=camp;
     
        namecamp.setText(camp.getNom());
        
    
        descriptioncomm.setText(camp.getDescription());
        typecamp.setText(camp.getType());
        locationcomm.setText(camp.getLocation());
       
        
    }
}
