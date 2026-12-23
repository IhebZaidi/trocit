/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Models.Club;
import Models.Communaute;
import Services.ClubServices;
import Services.CommunauteServices;
import com.edu.project.services.Mail;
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
public class ajouterClubController implements Initializable {

    @FXML
    private AnchorPane anchorme;
    @FXML
    private TextField nameclub;
    @FXML
    private TextField Managerclub;
    @FXML
    private TextField capaiteclub;
    @FXML
    private TextField locationclub;
 Communaute thiscamp;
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
        
                           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/AfficherCommunauteUser.fxml"));
                           Parent root =load.load();
                           AfficherCommunauteUserController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage s= new Stage();
                           s=(Stage)((Node)event.getSource()).getScene().getWindow();
                           s.setScene(ss);
                           s.show();
    }

    @FXML
    private void ajouterclub(ActionEvent event) throws IOException, Exception {
   
    
  
          
                  ClubServices c = new ClubServices();
          
  int i=Integer.parseInt(capaiteclub.getText());
            c.ajouterClub(new Club(nameclub.getText(), Managerclub.getText(), i, locationclub.getText()  ,thiscamp.getId()));
              Mail.sendMail("user@example.com", 1);
                Alert a = new Alert(Alert.AlertType.INFORMATION, "your club add success");
                a.show();
                            anchorme.setVisible(false);
        
                           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/AfficherCommunauteUser.fxml"));
                           Parent root =load.load();
                           AfficherCommunauteUserController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage s= new Stage();
                           s=(Stage)((Node)event.getSource()).getScene().getWindow();
                           s.setScene(ss);
                           s.show();
    }
    
    
     public void  getinfo (Communaute camp)
    {
        thiscamp=camp;
    }
}
