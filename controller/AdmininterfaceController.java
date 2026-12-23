package controller;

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

import models.User;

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
import services.Userservices;
import gui.MyListener_user;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.stage.StageStyle;

public class AdmininterfaceController implements Initializable {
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
    
    
    

    private List<User> fruits = new ArrayList<>();
    private Image image;
    private MyListener_user myListener;
    Userservices gs = new Userservices();
    @FXML
    private Button supprimer;
    @FXML
    private Button profile;
    @FXML
    private Label id;
    @FXML
    private Button ajoutere;
   

    private List<User> getData() {
        List<User> fruits = new ArrayList<>();
        
        fruits =gs.afficheruser();
        
        

        return fruits;
    }

    private void setChosenFruit(User fruit) {
        role.setText(fruit.getRole());
       jeton.setText(String.valueOf(fruit.getWallet().getNb_jeton()));
      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
        nom.setText(fruit.getNom());
        prenom.setText(fruit.getPrenom());
        email.setText(fruit.getEmail());
        adresse.setText(fruit.getAdresse());
        id.setText(Integer.toString(fruit.getId()));
        
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListener = new MyListener_user() {
               

                @Override
                public void onClickListener(User u) {
                         setChosenFruit(u);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../gui/adminitem.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                AdminitemController itemController = fxmlLoader.getController();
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
        
        gs.supprimeruser(Integer.valueOf(id.getText()));
       
        
    }

    @FXML
    private void profile(ActionEvent event) throws IOException {
        
        Parent root7 = FXMLLoader.load(getClass().getResource("../gui/Profil.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }

    @FXML
    private void ajouter(ActionEvent event) {
        
   
                             FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../gui/inscrir.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(ClientitemController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                           
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
        
        
    }

    

}
