/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Models.Club;
import Services.ClubServices;
import java.io.IOException;
import java.net.URL;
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
public class ModifierclubController implements Initializable {

    @FXML
    private AnchorPane anchorme;
    @FXML
    private TextField Manager_name;
    @FXML
    private TextField Club_name;
    @FXML
    private TextField Capacity;
    @FXML
    private TextField Location;
    Club thiscamp;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void annulerclub(ActionEvent event) throws IOException {
         anchorme.setVisible(false);
        
                           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/clubview.fxml"));
                           Parent root =load.load();
                           clubviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage s= new Stage();
                           s=(Stage)((Node)event.getSource()).getScene().getWindow();
                           s.setScene(ss);
                           s.show();
    }

    @FXML
    private void modiferclub(ActionEvent event) throws IOException {
         ClubServices s = new ClubServices();
                        

  int i=Integer.parseInt(Capacity.getText());  
                        System.out.println(thiscamp.getId());
                      s.modifierClub(new Club(Club_name.getText(), Manager_name.getText(),i,Location.getText()), thiscamp.getId());
                        Alert a = new Alert(Alert.AlertType.INFORMATION, "votre publication est modifier ");
                        a.show();
        
                          anchorme.setVisible(false);
        
                           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/clubview.fxml"));
                           Parent root =load.load();
                           clubviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage se= new Stage();
                           se=(Stage)((Node)event.getSource()).getScene().getWindow();
                           se.setScene(ss);
                           se.show();
        
        
        
    }
      public void  getinfo (Club camp)
    {
        thiscamp=camp;
     thiscamp.setId(camp.getId());
        Manager_name.setText(camp.getManager_name());
        
    
        Club_name.setText(camp.getClub_name());
        Location.setText(camp.getLocation());
        Capacity.setText(""+camp.getCapacity());
       
        
    }
}
