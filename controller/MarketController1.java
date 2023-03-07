package Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import gui.MyListener;
import gui.MyListener1;
import models.association;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import services.associationservice;

public class MarketController1 implements Initializable {
    @FXML
    private VBox chosenFruitCard;
/*
    @FXML
    private Label fruitNameLable;*/
     @FXML
    private Label role;
      @FXML
    private Label jeton;
       @FXML
    private Label adresse;
      @FXML
    private Label email;
       @FXML
    private Label nom;
      @FXML
    private Label prenom;
/*
    @FXML
    private Label fruitPriceLabel;*/
/*
    @FXML
    private ImageView fruitImg;
*/
    @FXML
    private ScrollPane scroll;

    @FXML
    private GridPane grid;
    
    
    

    private List<association> fruits = new ArrayList<>();
    private Image image;
    private MyListener1 myListener1;
    associationservice gs = new associationservice();
    @FXML
    private Button supprimer;
    @FXML
    private Button profile;

    private List<association> getData() {
        List<association> fruits = new ArrayList<>();
        
        fruits =gs.affichAssociation();
        
        

        return fruits;
    }

    private void setChosenFruit(association fruit) {
        role.setText(fruit.getNom());
        prenom.setText(fruit.getResponsable());      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
        nom.setText(fruit.getNom());
        prenom.setText(fruit.getAdresse());
        email.setText(fruit.getMetier());
        adresse.setText(fruit.getAdresse());
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListener1 = new MyListener1() {
               

                @Override
                public void onClickListener(association u) {
                         setChosenFruit(u);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../views1/item.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                ItemController itemController = fxmlLoader.getController();
                itemController.setData(fruits.get(i),myListener1);

                if (column == 3) {
                    column = 0;
                    row++;
                }

                grid.add(anchorPane, column++, row); //(child,column,row)
                //set grid width
                grid.setMinWidth(Region.USE_COMPUTED_SIZE);
                grid.setPrefWidth(Region.USE_COMPUTED_SIZE);
                grid.setMaxWidth(Region.USE_PREF_SIZE);

                //set grid height
                grid.setMinHeight(Region.USE_COMPUTED_SIZE);
                grid.setPrefHeight(Region.USE_COMPUTED_SIZE);
                grid.setMaxHeight(Region.USE_PREF_SIZE);

                GridPane.setMargin(anchorPane, new Insets(10));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void supprimer(ActionEvent event) {
    }

    @FXML
    private void profile(ActionEvent event) throws IOException {
        
        Parent root7 = FXMLLoader.load(getClass().getResource("../gui/profile.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }

}
