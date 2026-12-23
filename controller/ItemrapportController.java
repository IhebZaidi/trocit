/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import gui.MyListenerRapport;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import javafx.scene.input.MouseEvent;

import models.Rapport;

/**
 * FXML Controller class
 *
 * @author MSI
 */
public class ItemrapportController implements Initializable {

    @FXML
    private Label nameLabel;
    @FXML
    private Label priceLable;
    @FXML
    private void click1(MouseEvent event) {
         myListenerRapport.onClickListener11(fruit);
    }
private Rapport fruit;
    private MyListenerRapport myListenerRapport;
    
    
    
     public void setData(Rapport fruit, MyListenerRapport myListenerRapport) {
        this.fruit = fruit;
        this.myListenerRapport = myListenerRapport;
        nameLabel.setText(fruit.getTitre_rapport());
        priceLable.setText( fruit.getDescription_produit());
        
    }
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    
    
}
