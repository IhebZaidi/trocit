/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Models.Communaute;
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
public class ajoutercommunauteController implements Initializable {

    @FXML
    private AnchorPane anchorme;
    @FXML
    private TextField namecamp;
    @FXML
    private TextField descriptionc;
    @FXML
    private TextField locationcom;
    @FXML
    private TextField typecamp;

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
    private void ajoutercommunaute(ActionEvent event) throws IOException, Exception {
        
          LocalDate localDate = LocalDate.now();
          
                  CommunauteServices c = new CommunauteServices();
          

            c.ajouterCommunaute(new Communaute(namecamp.getText(), descriptionc.getText(), typecamp.getText(), locationcom.getText()  ,Date.valueOf(localDate)));
                  Mail.sendMail("user@example.com", 1);
            Alert a = new Alert(Alert.AlertType.INFORMATION, "your communaute add success");
                a.show();
              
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
    
}
