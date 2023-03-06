/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Services.RatingService;
import java.io.IOException;
import java.net.URL;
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
import org.controlsfx.control.Rating;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class AjoutercratingController implements Initializable {

    @FXML
    private AnchorPane anchorme;
    @FXML
    private TextField namecamp;
    @FXML
    private Rating rating;

   Models.Rating rate; 
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        // TODO
    }    

    @FXML
    private void annulerrate(ActionEvent event) throws IOException {
        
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
    private void ajouterrate(ActionEvent event) throws IOException {
        
     
          
                  RatingService c = new RatingService();
          int i=0;

            c.ajouterRating(new Models.Rating(i,namecamp.getText(),(int) rating.getRating(),rate.getId_comm(),rate.getId_utilisateur()));
                Alert a = new Alert(Alert.AlertType.INFORMATION, "your Avis add success");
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
    
    public void getinfo(Models.Rating rate)
    {
        this.rate=rate;
    }
    
}
