/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Wallet;
import services.Walletservices;

/**
 * FXML Controller class
 *
 * @author ncib
 */
public class AcheterjetonController implements Initializable {
//public static Wallet v = new Wallet();
    @FXML
    private TextField nbjeton;
    @FXML
    private Button confirmachat;
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void confirmachat(ActionEvent event) throws IOException {
        Walletservices wsd ;
        wsd = new Walletservices();
        int bb=WelcomeController.v.getWallet().getNb_transaction();
       
        int aa=Integer.valueOf(nbjeton.getText()) + WelcomeController.v.getWallet().getNb_jeton();
        System.out.println(bb);
        bb++;
         System.out.println(bb);
       Wallet t = new Wallet(aa,bb,"azeeza");
       wsd.modifierwallet(t,WelcomeController.v.getWallet().getId_wallet());
       
       Parent root4 = FXMLLoader.load(getClass().getResource("../gui/welcome.fxml"));
            Scene scene4= new Scene(root4);
            Stage stage4;
            stage4 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage4.setScene(scene4);
            stage4.show(); 
        
    }
    
}
