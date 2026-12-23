/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Interface.MyListener11;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import javafx.scene.input.MouseEvent;

import Models.Rapport;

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
         myListener11.onClickListener11(fruit);
    }
private Rapport fruit;
    private MyListener11 myListener11;
    
    
    
     public void setData(Rapport fruit, MyListener11 myListener11) {
        this.fruit = fruit;
        this.myListener11 = myListener11;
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
