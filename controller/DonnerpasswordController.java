/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

//import static controller.WelcomeController.v;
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
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import models.User;
import services.Userservices;

/**
 * FXML Controller class
 *
 * @author ncib
 */
public class DonnerpasswordController implements Initializable {
    public static User v = new User();

    @FXML
    private PasswordField password;
    @FXML
    private Button confirmer;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void confirmer(ActionEvent event) throws IOException {
        Userservices GS = new Userservices();
        int id;
        
        id = GS.Login1(WelcomeController.az , password.getText());
       // ab= GS.Verifypwd(WelcomeController.az,password.getText());
        if (id!= (-1)){
        GS.supprimeruser(WelcomeController.v.getId());
        Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("erreur !");
                alert.setHeaderText(null);
                alert.setContentText("utilisateur supprimer!");
                alert.showAndWait();
        }
        else{
        Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("erreur !");
                alert.setHeaderText(null);
                alert.setContentText("password incorrect!");
                alert.showAndWait();
        }
        
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/welcome.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }
    
}
