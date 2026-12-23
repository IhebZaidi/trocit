/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import models.cagnotte;
import services.cagnotteservice;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class AjoutcagnotteController implements Initializable {

    @FXML
    private TextField montant;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    
    @FXML
    private void valider(ActionEvent event) throws SQLException {
        cagnotteservice ds = new cagnotteservice();
        cagnotte d = new cagnotte (Integer.valueOf(montant.getText()));
        ds.ajoutmantant(Integer.valueOf(montant.getText()));

                        
       System.out.println("Done!");
       Alert a = new Alert(Alert.AlertType.INFORMATION, "merci pour votre Don");
       a.show();

    }
                        

                        //ds.ajoutDon(d);
                        //System.out.println("Done!");
}
