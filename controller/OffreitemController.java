package controller;

import Models.Troc;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import gui.MyListenerTroc;
import gui.MyListner_offre;
import gui.MyListner_offre;
import models.Offre;

public class OffreitemController {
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

    private Offre fruit;
    private MyListner_offre myListener;

    public void setData(Offre fruit, MyListner_offre myListener) {
        this.fruit = fruit;
        this.myListener = myListener;
        nameLabel.setText(fruit.getTitre());
        priceLable.setText( fruit.getType());
        
    }
}
