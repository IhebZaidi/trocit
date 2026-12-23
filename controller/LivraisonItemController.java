/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Models.Livraison;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import gui.MyListenerLivraison;

/**
 * FXML Controller class
 *
 * @author Youssef
 */
public class LivraisonItemController {

    @FXML
    private Label nameLabel;

    @FXML
    private Label priceLable;

    @FXML
    private ImageView img;

    @FXML
    private void click(MouseEvent mouseEvent) {
        myListener.onClickListener(fruit);
    }

    private Livraison fruit;
    private MyListenerLivraison myListener;

    public void setData(Livraison fruit, MyListenerLivraison myListener) {
        this.fruit = fruit;
        this.myListener = myListener;
        nameLabel.setText(fruit.getEtat());
        priceLable.setText( fruit.getDate_demande().toString());
        
    }
}
