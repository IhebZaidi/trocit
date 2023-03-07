/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import gui.MyListener_user;
import gui.MyListner_offre;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import models.Offre;
import models.User;
import services.Userservices;
import services.offreService;

/**
 * FXML Controller class
 *
 * @author ncib
 */
public class OffreadminController implements Initializable {

    @FXML
    private VBox chosenFruitCard;
    @FXML
    private Label id;
    @FXML
    private ScrollPane scroll;
    @FXML
    private GridPane grid;
    private Label prenom;
    private Label jeton;
    private Label nom;
    private Label adresse;
    @FXML
    private Label email;
    private Label role;
    @FXML
    private Button supprimer;
    @FXML
    private Button profile;

    /**
     * Initializes the controller class.
     */
     private List<Offre> fruits = new ArrayList<>();
    private Image image;
    private MyListner_offre myListener;
    offreService gs = new offreService();
    @FXML
    private Label date;
    @FXML
    private Label type;
    @FXML
    private Label description;
    @FXML
    private Label categorie;
    @FXML
    private Label titre;
    
   

    private List<Offre> getData() {
        List<Offre> fruits = new ArrayList<>();
        
        fruits =gs.afficherOffre();
        
        

        return fruits;
    }

    private void setChosenFruit(Offre fruit) {
        titre.setText(fruit.getTitre());
       type.setText(fruit.getType());
      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
        description.setText(fruit.getDescription());
        date.setText(fruit.getDate().toString());
        categorie.setText(fruit.getCategorie().getNom());
        id.setText(Integer.toString(fruit.getId()));
        
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListener = new MyListner_offre() {
               

                @Override
                public void onClickListener(Offre u) {
                         setChosenFruit(u);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../gui/offreitem.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                OffreitemController itemController = fxmlLoader.getController();
                itemController.setData(fruits.get(i),myListener);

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
         Alert alert2 = new Alert(Alert.AlertType.INFORMATION);
		alert2.setTitle("Suppression");
		alert2.setHeaderText(null);
		alert2.setContentText("Offre supprimée avec succés!");
        gs.supprimerOffre(Integer.valueOf(id.getText()));
                alert2.showAndWait();
       
        
    }

    @FXML
    private void profile(ActionEvent event) throws IOException {
        
            Parent root2 = FXMLLoader.load(getClass().getResource("../gui/Catrgorieadmin.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }

    

}

