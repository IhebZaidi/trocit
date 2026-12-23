//DonUserController
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import static Controller.AssociationADMINController.x;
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
import models.Don;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import service.Donservice;

public class DonUserController implements Initializable {
    @FXML
    private VBox chosenFruitCard;
    @FXML
    private Button profile;
    @FXML
    private ScrollPane scroll;
    @FXML
    private GridPane grid;
    @FXML
    private Label image;
    
    
    

    private List<Don> fruits = new ArrayList<>();
    private MyListener myListener;
    Donservice gs = new Donservice();
    @FXML
    private Label jeton;
    @FXML
    private Label nom;
    @FXML
    private Label produit;
    @FXML
    private Button supprimerE;
    @FXML
    private Label id;
    
    @FXML
    private Label id_association;
    @FXML
    private Label date;
    @FXML
    private Label discription;
    
    public static int f;
        public static int h;

    
    LocalDate localDate = LocalDate.now();
    @FXML
    private Button ModfierExpertise;

    
    private List<Don> getData() {
        
        List<Don> fruits = new ArrayList<>();
        fruits =gs.affichDon();
        
        

        return fruits;
    }

    private void setChosenFruit(Don fruit) {
        nom.setText(fruit.getNom());
        id.setText(String.valueOf(fruit.getId_don()));
        produit.setText(fruit.getProduit());
        discription.setText(fruit.getDescription());
        image.setText(fruit.getImage());
        id_association.setText(String.valueOf(fruit.getId_association()));
        jeton.setText(String.valueOf(fruit.getJeton()));
        date.setText(localDate.toString()); 
        f = Integer.valueOf(id.getText());
        h = Integer.valueOf(id_association.getText());


       
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListener = new MyListener() {
               

                @Override
                public void onClickListener(Don u) {
                         setChosenFruit(u);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../views/item.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                ItemController itemController = fxmlLoader.getController();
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
    private void profile(ActionEvent event) throws IOException {
        
        Parent root7 = FXMLLoader.load(getClass().getResource("../gui/profile.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }


    @FXML
    private void ModfierExpertise(ActionEvent event) throws IOException {
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/modifDon.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
    }

    @FXML
    private void supprimerE(ActionEvent event) {
        Donservice ds = new Donservice();
       Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Supprimer Don");
		alert.setHeaderText(null);
		alert.setContentText("Don supprimé avec succès ! !");
		alert.showAndWait();
       gs.supprimeDon(DonUserController.f);
    }

}

